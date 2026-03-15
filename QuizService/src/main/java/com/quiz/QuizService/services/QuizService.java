package com.quiz.QuizService.services;

import com.quiz.QuizService.entity.Quiz;
import org.springframework.stereotype.Service;

import java.util.List;


public interface QuizService {

    List<Quiz> getAllQuiz();
    Quiz createQuiz(Quiz quiz);
    Quiz getOne(Long id);
}
