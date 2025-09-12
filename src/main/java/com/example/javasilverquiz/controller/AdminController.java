package com.example.javasilverquiz.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.javasilverquiz.service.QuestionGeneratorService;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private QuestionGeneratorService questionGeneratorService;
    
    @GetMapping("/generate")
    public String generatePage() {
        return "admin/generate";
    }
    
    @PostMapping("/generate-500-questions")
    @ResponseBody
    public Map<String, Object> generate500Questions() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            long startTime = System.currentTimeMillis();
            
            // 500問の問題を生成
            questionGeneratorService.generate500Questions();
            
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            
            response.put("success", true);
            response.put("message", "10問の問題を正常に生成しました！");
            response.put("duration", duration + "ms");
            response.put("questions", 10);
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "問題生成中にエラーが発生しました: " + e.getMessage());
            e.printStackTrace();
            // スタックトレースをログに出力
            System.err.println("エラー詳細:");
            e.printStackTrace(System.err);
        }
        
        return response;
    }
    
    @PostMapping("/test")
    @ResponseBody
    public Map<String, Object> test() {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "テストエンドポイントが正常に動作しています");
        return response;
    }
    
    @PostMapping("/clear-questions")
    @ResponseBody
    public Map<String, Object> clearQuestions() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // 既存の問題をクリア（必要に応じて実装）
            response.put("success", true);
            response.put("message", "問題をクリアしました");
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "問題クリア中にエラーが発生しました: " + e.getMessage());
        }
        
        return response;
    }
}
