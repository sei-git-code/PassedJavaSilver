package com.example.javasilverquiz.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.example.javasilverquiz.entity.Question;
import com.example.javasilverquiz.model.QuizSession;
import com.example.javasilverquiz.service.QuizService;

import jakarta.servlet.http.HttpSession;

@Controller
@SessionAttributes("quizSession")
public class QuizController {
    
    @Autowired
    private QuizService quizService;
    
    @ModelAttribute("quizSession")
    public QuizSession createQuizSession() {
        List<Question> questions = quizService.getAllQuestions();
        return new QuizSession(questions);
    }
    
    @GetMapping("/")
    public String home() {
        return "index";
    }
    
    @GetMapping("/start")
    public String startQuiz(@ModelAttribute("quizSession") QuizSession quizSession, Model model) {
        quizSession.setCurrentQuestionIndex(0);
        model.addAttribute("quizSession", quizSession);
        return "redirect:/quiz";
    }
    
    @GetMapping("/quiz")
    public String showQuiz(@ModelAttribute("quizSession") QuizSession quizSession, Model model) {
        Question currentQuestion = quizSession.getCurrentQuestion();
        if (currentQuestion == null) {
            return "redirect:/result";
        }
        
        model.addAttribute("currentQuestion", currentQuestion);
        model.addAttribute("currentQuestionNumber", quizSession.getCurrentQuestionIndex() + 1);
        model.addAttribute("totalQuestions", quizSession.getTotalQuestions());
        model.addAttribute("reviewCount", quizSession.getReviewCount());
        
        return "quiz";
    }
    
    @PostMapping("/quiz/answer")
    public String submitAnswer(@ModelAttribute("quizSession") QuizSession quizSession,
                             @RequestParam("answerIndex") int answerIndex,
                             @RequestParam("action") String action) {
        
        Question currentQuestion = quizSession.getCurrentQuestion();
        if (currentQuestion != null) {
            quizSession.addUserAnswer(currentQuestion.getId(), answerIndex);
        }
        
        if ("next".equals(action)) {
            quizSession.setCurrentQuestionIndex(quizSession.getCurrentQuestionIndex() + 1);
        } else if ("back".equals(action)) {
            if (quizSession.getCurrentQuestionIndex() > 0) {
                quizSession.setCurrentQuestionIndex(quizSession.getCurrentQuestionIndex() - 1);
            }
        }
        
        return "redirect:/quiz";
    }
    
    @PostMapping("/quiz/answer-ajax")
    @ResponseBody
    public Map<String, Object> submitAnswerAjax(HttpSession session,
                                              @RequestParam("answerIndex") int answerIndex,
                                              @RequestParam("action") String action) {
        QuizSession quizSession = (QuizSession) session.getAttribute("quizSession");
        if (quizSession == null) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "セッションが見つかりません");
            return errorResponse;
        }
        
        Question currentQuestion = quizSession.getCurrentQuestion();
        if (currentQuestion != null) {
            quizSession.addUserAnswer(currentQuestion.getId(), answerIndex);
        }
        
        if ("next".equals(action)) {
            quizSession.setCurrentQuestionIndex(quizSession.getCurrentQuestionIndex() + 1);
        } else if ("back".equals(action)) {
            if (quizSession.getCurrentQuestionIndex() > 0) {
                quizSession.setCurrentQuestionIndex(quizSession.getCurrentQuestionIndex() - 1);
            }
        }
        
        Map<String, Object> response = new HashMap<>();
        Question newQuestion = quizSession.getCurrentQuestion();
        if (newQuestion != null) {
            response.put("success", true);
            response.put("questionText", newQuestion.getContent());
            
            // 選択肢の内容を取得
            List<String> options = newQuestion.getChoices().stream()
                .sorted((c1, c2) -> Integer.compare(c1.getSortOrder(), c2.getSortOrder()))
                .map(choice -> choice.getContent())
                .collect(java.util.stream.Collectors.toList());
            response.put("options", options);
            
            response.put("currentQuestionNumber", quizSession.getCurrentQuestionIndex() + 1);
            response.put("totalQuestions", quizSession.getTotalQuestions());
            response.put("reviewCount", quizSession.getReviewCount());
            response.put("selectedAnswer", quizSession.getUserAnswer(newQuestion.getId()));
        } else {
            response.put("success", false);
            response.put("redirect", "/result");
        }
        
        return response;
    }
    
    @PostMapping("/quiz/review")
    public String toggleReview(@ModelAttribute("quizSession") QuizSession quizSession) {
        Question currentQuestion = quizSession.getCurrentQuestion();
        if (currentQuestion != null) {
            boolean wasReviewed = quizSession.getReviewFlags().getOrDefault(currentQuestion.getId(), false);
            quizSession.toggleReviewFlag(currentQuestion.getId());
            
            if (!wasReviewed) {
                quizSession.incrementReviewCount();
            } else {
                quizSession.setReviewCount(Math.max(0, quizSession.getReviewCount() - 1));
            }
        }
        
        return "redirect:/quiz";
    }
    
    @GetMapping("/result")
    public String showResult(@ModelAttribute("quizSession") QuizSession quizSession, Model model) {
        quizSession.setEndTime(java.time.LocalDateTime.now());
        model.addAttribute("quizSession", quizSession);
        return "result";
    }
}
