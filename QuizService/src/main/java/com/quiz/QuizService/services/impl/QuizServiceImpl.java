package com.quiz.QuizService.services.impl;

import com.quiz.QuizService.entity.Quiz;
import com.quiz.QuizService.repository.QuizRepo;
import com.quiz.QuizService.services.QuizService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizServiceImpl implements QuizService {

    private QuizRepo repo;

    public QuizServiceImpl(QuizRepo repo){
        this.repo = repo;
    }


    @Override
    public List<Quiz> getAllQuiz() {
        return repo.findAll();
    }

    @Override
    public Quiz createQuiz(Quiz quiz) {
        return repo.save(quiz);
    }

    @Override
    public Quiz getOne(Long id) {
        return repo.findById(id).orElseThrow(()-> new RuntimeException("Quiz not found"));
    }
}
