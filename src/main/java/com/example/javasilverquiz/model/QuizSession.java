package com.example.javasilverquiz.model;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.javasilverquiz.entity.Question;

public class QuizSession {
    private int currentQuestionIndex;
    private int totalQuestions;
    private int reviewCount;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private List<Question> questions;
    private Map<Long, Integer> userAnswers; // questionId -> selectedAnswerIndex
    private Map<Long, Boolean> reviewFlags; // questionId -> isReviewed
    
    public QuizSession() {
        this.currentQuestionIndex = 0;
        this.reviewCount = 0;
        this.startTime = LocalDateTime.now();
        this.userAnswers = new HashMap<>();
        this.reviewFlags = new HashMap<>();
    }
    
    public QuizSession(List<Question> questions) {
        this();
        this.questions = questions;
        this.totalQuestions = questions.size();
    }
    
    // Getters and Setters
    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }
    
    public void setCurrentQuestionIndex(int currentQuestionIndex) {
        this.currentQuestionIndex = currentQuestionIndex;
    }
    
    public int getTotalQuestions() {
        return totalQuestions;
    }
    
    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }
    
    public int getReviewCount() {
        return reviewCount;
    }
    
    public void setReviewCount(int reviewCount) {
        this.reviewCount = reviewCount;
    }
    
    public LocalDateTime getStartTime() {
        return startTime;
    }
    
    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }
    
    public LocalDateTime getEndTime() {
        return endTime;
    }
    
    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }
    
    public List<Question> getQuestions() {
        return questions;
    }
    
    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }
    
    public Map<Long, Integer> getUserAnswers() {
        return userAnswers;
    }
    
    public void setUserAnswers(Map<Long, Integer> userAnswers) {
        this.userAnswers = userAnswers;
    }
    
    public Map<Long, Boolean> getReviewFlags() {
        return reviewFlags;
    }
    
    public void setReviewFlags(Map<Long, Boolean> reviewFlags) {
        this.reviewFlags = reviewFlags;
    }
    
    public Question getCurrentQuestion() {
        if (questions != null && currentQuestionIndex < questions.size()) {
            return questions.get(currentQuestionIndex);
        }
        return null;
    }
    
    public void incrementReviewCount() {
        this.reviewCount++;
    }
    
    public void addUserAnswer(Long questionId, int answerIndex) {
        if (userAnswers != null) {
            userAnswers.put(questionId, answerIndex);
        }
    }
    
    public void toggleReviewFlag(Long questionId) {
        if (reviewFlags != null) {
            reviewFlags.put(questionId, !reviewFlags.getOrDefault(questionId, false));
        }
    }
    
    public Integer getUserAnswer(Long questionId) {
        return userAnswers != null ? userAnswers.get(questionId) : null;
    }
    
    public boolean isReviewed(Long questionId) {
        return reviewFlags != null ? reviewFlags.getOrDefault(questionId, false) : false;
    }
}
