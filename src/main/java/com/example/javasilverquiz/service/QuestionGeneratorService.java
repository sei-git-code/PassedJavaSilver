package com.example.javasilverquiz.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.javasilverquiz.entity.Choice;
import com.example.javasilverquiz.entity.Question;
import com.example.javasilverquiz.entity.Question.QuestionType;
import com.example.javasilverquiz.repository.QuestionRepository;

@Service
public class QuestionGeneratorService {
    
    @Autowired
    private QuestionRepository questionRepository;
    
    public void generate500Questions() {
        try {
            System.out.println("問題生成を開始します...");
            
            List<Question> questions = new ArrayList<>();
            
            // 問題1: 基本文法 - 変数宣言
            questions.add(createQuestion(
                "次の変数宣言のうち、正しいものはどれか？",
                new String[]{
                    "int x = 10;",
                    "int x = 10.5;",
                    "int x = \"10\";",
                    "int x = true;"
                },
                0,
                "int型には整数値のみ代入できます。10.5はdouble型、\"10\"はString型、trueはboolean型です。"
            ));
            
            // 問題2: 配列
            questions.add(createQuestion(
                "次の配列の宣言で正しいものはどれか？",
                new String[]{
                    "int[] array = new int[5];",
                    "int array[] = new int[];",
                    "int[] array = new int[5.0];",
                    "int array = new int[5];"
                },
                0,
                "配列の宣言は「型[] 変数名 = new 型[サイズ];」の形式で、サイズは整数で指定する必要があります。"
            ));
            
            // 問題3: ループ文
            questions.add(createQuestion(
                "次のfor文の実行結果として正しいものはどれか？\n\nfor(int i = 0; i < 3; i++) {\n    System.out.print(i);\n}",
                new String[]{
                    "012",
                    "123",
                    "0123",
                    "コンパイルエラー"
                },
                0,
                "iは0から始まり、i < 3の条件で0, 1, 2が出力されます。"
            ));
            
            // 問題4: 文字列操作
            questions.add(createQuestion(
                "次のコードの実行結果として正しいものはどれか？\n\nString str = \"Hello\";\nstr.concat(\" World\");\nSystem.out.println(str);",
                new String[]{
                    "Hello",
                    "Hello World",
                    "World",
                    "コンパイルエラー"
                },
                0,
                "Stringは不変オブジェクトのため、concatメソッドは新しいStringを返しますが、元のstrは変更されません。"
            ));
            
            // 問題5: オブジェクト指向 - 継承
            questions.add(createQuestion(
                "次のクラス定義で正しいものはどれか？",
                new String[]{
                    "public class Test extends Object {}",
                    "public class test extends Object {}",
                    "public Class Test extends Object {}",
                    "Public class Test extends Object {}"
                },
                0,
                "クラス名は大文字で始まり、予約語は正確に記述する必要があります。すべてのクラスはObjectクラスを継承します。"
            ));
            
            // 問題6: 例外処理
            questions.add(createQuestion(
                "次の例外処理で正しいものはどれか？",
                new String[]{
                    "try { } catch(Exception e) { } finally { }",
                    "try { } finally { }",
                    "catch(Exception e) { }",
                    "try { } catch { }"
                },
                0,
                "try文にはcatch文またはfinally文（または両方）が必要です。catch文には例外の型と変数名が必要です。"
            ));
            
            // 問題7: コレクション
            questions.add(createQuestion(
                "ArrayListについて正しい説明はどれか？",
                new String[]{
                    "要素の重複を許可しない",
                    "要素の順序を保持しない",
                    "動的にサイズが変更される",
                    "キーと値のペアを格納する"
                },
                2,
                "ArrayListは動的配列で、要素の追加・削除に応じてサイズが自動的に変更されます。"
            ));
            
            // 問題8: ラムダ式
            questions.add(createQuestion(
                "次のラムダ式の記述で正しいものはどれか？",
                new String[]{
                    "x -> x * 2",
                    "x => x * 2",
                    "x { return x * 2; }",
                    "function(x) { return x * 2; }"
                },
                0,
                "Javaのラムダ式は「引数 -> 処理」の形式で記述します。"
            ));
            
            // 問題9: アクセス修飾子
            questions.add(createQuestion(
                "次のアクセス修飾子のうち、最も制限が厳しいものはどれか？",
                new String[]{
                    "private",
                    "protected",
                    "public",
                    "package-private"
                },
                0,
                "アクセス修飾子の制限の厳しさは、private > package-private > protected > public の順です。"
            ));
            
            // 問題10: 静的メソッド
            questions.add(createQuestion(
                "次のコードの実行結果として正しいものはどれか？\n\nclass Test {\n    static int x = 5;\n    public static void main(String[] args) {\n        System.out.println(x);\n    }\n}",
                new String[]{
                    "5",
                    "0",
                    "null",
                    "コンパイルエラー"
                },
                0,
                "static変数はクラスがロードされた時に初期化され、mainメソッドからアクセスできます。"
            ));
            
            // データベースに一括保存
            questionRepository.saveAll(questions);
            
            System.out.println("問題生成完了: " + questions.size() + "問");
            System.out.println("データベース保存完了: " + questions.size() + "問の問題を生成しました！");
            
        } catch (Exception e) {
            System.err.println("問題生成中にエラーが発生しました: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
    
    private Question createQuestion(String content, String[] choices, int correctIndex, String explanation) {
        Question question = new Question();
        question.setContent(content);
        question.setType(QuestionType.SINGLE);
        question.setExplanation(explanation);
        question.setCreatedAt(LocalDateTime.now());
        
        List<Choice> choiceList = new ArrayList<>();
        for (int i = 0; i < choices.length; i++) {
            Choice choice = new Choice();
            choice.setContent(choices[i]);
            choice.setSortOrder(i + 1);
            choice.setIsCorrect(i == correctIndex);
            choice.setQuestion(question);
            choiceList.add(choice);
        }
        
        question.setChoices(choiceList);
        return question;
    }
    
    
}
