package com.baiburin.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baiburin.model.Quiz;

/**
 * QuizDao
 */
public interface QuizDao extends JpaRepository<Quiz, Integer> {

}
