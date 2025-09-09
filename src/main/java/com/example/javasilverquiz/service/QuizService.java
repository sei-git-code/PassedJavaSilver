package com.example.javasilverquiz.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.javasilverquiz.model.Question;

@Service
public class QuizService {
    
    public List<Question> getAllQuestions() {
        List<Question> questions = new ArrayList<>();
        
        // サンプル問題を追加（実際のJava Silver問題に置き換える）
        questions.add(new Question(1, 
            """
            次のコードの実行結果として正しいものはどれか？

            public class Test {
                public static void main(String[] args) {
                    int x = 5;
                    int y = x++;
                    System.out.println(x + ", " + y);
                }
            }
            """,
            Arrays.asList("5, 5", "6, 5", "5, 6", "6, 6"),
            1));
            
        questions.add(new Question(2,
            "次の配列の宣言で正しいものはどれか？",
            Arrays.asList("int[] arr = new int[5];", "int arr[] = new int[5];", "int[] arr = {1, 2, 3};", "すべて正しい"),
            3));
            
        questions.add(new Question(3,
            """
            次のコードの実行結果として正しいものはどれか？

            String str = "Hello";
            str.concat(" World");
            System.out.println(str);
            """,
            Arrays.asList("Hello", "Hello World", "コンパイルエラー", "実行時エラー"),
            0));
            
        // 60問のサンプル問題を生成（実際の実装ではデータベースから読み込む）
        for (int i = 4; i <= 60; i++) {
            questions.add(new Question(i,
                "問題文 " + i + " - これはサンプル問題です。実際のJava Silver試験問題に置き換えてください。",
                Arrays.asList("選択肢A", "選択肢B", "選択肢C", "選択肢D"),
                i % 4));
        }
        
        return questions;
    }
    
    public Question getQuestionById(int id) {
        return getAllQuestions().stream()
                .filter(q -> q.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
