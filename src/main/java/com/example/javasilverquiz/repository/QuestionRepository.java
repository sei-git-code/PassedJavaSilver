package com.example.javasilverquiz.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.javasilverquiz.entity.Question;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    
    @Query("SELECT q FROM Question q LEFT JOIN FETCH q.choices WHERE q.id = :id")
    Optional<Question> findByIdWithChoices(@Param("id") Long id);
    
    @Query("SELECT q FROM Question q LEFT JOIN FETCH q.choices ORDER BY q.id")
    List<Question> findAllWithChoices();
    
    @Query("SELECT q FROM Question q LEFT JOIN FETCH q.choices LEFT JOIN FETCH q.questionTags qt LEFT JOIN FETCH qt.tag WHERE qt.tag.name = :tagName")
    List<Question> findByTagName(@Param("tagName") String tagName);
    
    @Query("SELECT COUNT(q) FROM Question q")
    long countAllQuestions();
}
