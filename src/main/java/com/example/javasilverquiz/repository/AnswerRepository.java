package com.example.javasilverquiz.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.javasilverquiz.entity.Answer;
import com.example.javasilverquiz.entity.User;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {
    
    List<Answer> findByUserOrderByAnsweredAtDesc(User user);
    
    @Query("SELECT a FROM Answer a WHERE a.user.id = :userId ORDER BY a.answeredAt DESC")
    List<Answer> findByUserIdOrderByAnsweredAtDesc(@Param("userId") UUID userId);
    
    @Query("SELECT COUNT(a) FROM Answer a WHERE a.user.id = :userId AND a.isCorrect = true")
    long countCorrectAnswersByUserId(@Param("userId") UUID userId);
    
    @Query("SELECT COUNT(a) FROM Answer a WHERE a.user.id = :userId")
    long countTotalAnswersByUserId(@Param("userId") UUID userId);
    
    @Query("SELECT a FROM Answer a WHERE a.user.id = :userId AND a.question.id = :questionId")
    Answer findByUserIdAndQuestionId(@Param("userId") UUID userId, @Param("questionId") Long questionId);
}
