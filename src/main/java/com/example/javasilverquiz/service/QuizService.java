package com.example.javasilverquiz.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.javasilverquiz.entity.Choice;
import com.example.javasilverquiz.entity.Question;
import com.example.javasilverquiz.entity.Question.QuestionType;
import com.example.javasilverquiz.repository.QuestionRepository;

@Service
public class QuizService {
    
    @Autowired
    private QuestionRepository questionRepository;
    
    public List<Question> getAllQuestions() {
        List<Question> dbQuestions = questionRepository.findAllWithChoices();
        if (!dbQuestions.isEmpty()) {
            return dbQuestions;
        }
        
        // データベースに問題がない場合は、サンプル問題を生成して保存
        return createSampleQuestions();
    }
    
    private List<Question> createSampleQuestions() {
        List<Question> questions = new ArrayList<>();
        
        // サンプル問題を追加（実際のJava Silver問題に置き換える）
        Question question1 = new Question(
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
            "インクリメント演算子の後置き（x++）は、値を返してからインクリメントします。",
            QuestionType.SINGLE
        );
        
        List<Choice> choices1 = Arrays.asList(
            new Choice(question1, "5, 5", false, 0),
            new Choice(question1, "6, 5", true, 1),
            new Choice(question1, "5, 6", false, 2),
            new Choice(question1, "6, 6", false, 3)
        );
        question1.setChoices(choices1);
        questions.add(question1);
            
        // 問題2: 配列の宣言
        Question question2 = new Question(
            "次の配列の宣言で正しいものはどれか？",
            "Javaでは複数の配列宣言方法があります。",
            QuestionType.SINGLE
        );
        
        List<Choice> choices2 = Arrays.asList(
            new Choice(question2, "int[] arr = new int[5];", true, 0),
            new Choice(question2, "int arr[] = new int[5];", true, 1),
            new Choice(question2, "int[] arr = {1, 2, 3};", true, 2),
            new Choice(question2, "すべて正しい", true, 3)
        );
        question2.setChoices(choices2);
        questions.add(question2);
        
        // 問題3: 例外処理
        Question question3 = new Question(
            "Javaの例外処理について正しい記述はどれか？",
            "Javaの例外処理の仕組みを理解しましょう。",
            QuestionType.SINGLE
        );
        
        List<Choice> choices3 = Arrays.asList(
            new Choice(question3, "try-catch文では、finallyブロックは必須である", false, 0),
            new Choice(question3, "RuntimeExceptionは、コンパイル時にチェックされる例外である", false, 1),
            new Choice(question3, "throwsキーワードを使用することで、メソッド内で発生する可能性のある例外を宣言できる", true, 2),
            new Choice(question3, "catch文では、複数の例外型を同時にキャッチすることはできない", false, 3)
        );
        question3.setChoices(choices3);
        questions.add(question3);
        
        // 問題4: String操作
        Question question4 = new Question(
            """
            次のコードの実行結果として正しいものはどれか？

            String str = "Hello";
            str.concat(" World");
            System.out.println(str);
            """,
            "Stringは不変オブジェクトなので、concatメソッドは新しいStringを返します。",
            QuestionType.SINGLE
        );
        
        List<Choice> choices4 = Arrays.asList(
            new Choice(question4, "Hello", true, 0),
            new Choice(question4, "Hello World", false, 1),
            new Choice(question4, "コンパイルエラー", false, 2),
            new Choice(question4, "実行時エラー", false, 3)
        );
        question4.setChoices(choices4);
        questions.add(question4);
        
        // 問題5: コレクションフレームワーク
        Question question5 = new Question(
            "Javaのコレクションフレームワークについて正しい記述はどれか？",
            "各コレクションクラスの特徴を理解しましょう。",
            QuestionType.SINGLE
        );
        
        List<Choice> choices5 = Arrays.asList(
            new Choice(question5, "ArrayListは、要素の挿入と削除が高速で、ランダムアクセスが遅いデータ構造である", false, 0),
            new Choice(question5, "HashMapは、キーと値のペアを格納し、キーによる高速な検索が可能なデータ構造である", true, 1),
            new Choice(question5, "LinkedListは、内部で配列を使用しており、メモリ効率が良いデータ構造である", false, 2),
            new Choice(question5, "TreeSetは、要素を任意の順序で格納し、挿入順序を保持するデータ構造である", false, 3)
        );
        question5.setChoices(choices5);
        questions.add(question5);
        
        // 問題6: 配列の合計計算（6行のコード）
        Question question6 = new Question(
            """
            次のコードの実行結果として正しいものはどれか？

            public class Test {
                public static void main(String[] args) {
                    int[] numbers = {1, 2, 3, 4, 5};
                    int sum = 0;
                    for (int i = 0; i < numbers.length; i++) {
                        sum += numbers[i];
                    }
                    System.out.println("合計: " + sum);
                }
            }
            """,
            "配列の要素を順番に足し合わせて合計を計算しています。",
            QuestionType.SINGLE
        );
        
        List<Choice> choices6 = Arrays.asList(
            new Choice(question6, "合計: 15", true, 0),
            new Choice(question6, "合計: 14", false, 1),
            new Choice(question6, "合計: 16", false, 2),
            new Choice(question6, "コンパイルエラー", false, 3)
        );
        question6.setChoices(choices6);
        questions.add(question6);
        
        // データベースに保存
        questionRepository.saveAll(questions);
        
        return questions;
    }
    
    public Question getQuestionById(Long id) {
        Optional<Question> question = questionRepository.findByIdWithChoices(id);
        return question.orElse(null);
    }
}
