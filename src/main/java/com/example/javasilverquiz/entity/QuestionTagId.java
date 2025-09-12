package com.example.javasilverquiz.entity;

import java.io.Serializable;
import java.util.Objects;

public class QuestionTagId implements Serializable {
    
    private Long question;
    private Long tag;
    
    // Constructors
    public QuestionTagId() {}
    
    public QuestionTagId(Long question, Long tag) {
        this.question = question;
        this.tag = tag;
    }
    
    // Getters and Setters
    public Long getQuestion() {
        return question;
    }
    
    public void setQuestion(Long question) {
        this.question = question;
    }
    
    public Long getTag() {
        return tag;
    }
    
    public void setTag(Long tag) {
        this.tag = tag;
    }
    
    // equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        QuestionTagId that = (QuestionTagId) o;
        return Objects.equals(question, that.question) && Objects.equals(tag, that.tag);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(question, tag);
    }
}
