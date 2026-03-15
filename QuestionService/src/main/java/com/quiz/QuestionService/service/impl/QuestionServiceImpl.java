package com.quiz.QuestionService.service.impl;

import com.quiz.QuestionService.entity.Question;
import com.quiz.QuestionService.repository.QuestionRepo;
import com.quiz.QuestionService.service.QuestionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {

    private QuestionRepo repo;

    public QuestionServiceImpl(QuestionRepo repo) {
        this.repo = repo;
    }

    @Override
    public Question create(Question question) {
        return repo.save(question);
    }

    @Override
    public List<Question> get() {
        return repo.findAll();
    }

    @Override
    public Question getOne(Long id) {
        return repo.findById(id).orElseThrow(()->new RuntimeException("Question Not found!!"));
    }

    @Override
    public List<Question> getQuestionsOfQuiz(Long quizId) {
        return repo.findByQuizId(quizId);
    }
}
