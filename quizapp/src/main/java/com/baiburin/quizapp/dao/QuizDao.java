package com.baiburin.quizapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baiburin.quizapp.model.Quiz;

/**
 * QuizDao
 */
public interface QuizDao extends JpaRepository<Quiz, Integer> {

}
