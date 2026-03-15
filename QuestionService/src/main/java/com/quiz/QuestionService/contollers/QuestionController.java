package com.quiz.QuestionService.contollers;

import com.quiz.QuestionService.entity.Question;
import com.quiz.QuestionService.service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    private QuestionService service;

    public QuestionController(QuestionService service) {
        this.service = service;
    }

    @PostMapping
    public Question createQuestion(@RequestBody Question Que){
        return service.create(Que);
    }

    @GetMapping
    public List<Question> getAllQuestions(){
        return service.get();

    }

    @GetMapping("/{Id}")
    public Question getOne(@PathVariable Long Id){
        return service.getOne(Id);
    }

    @GetMapping("/quiz/{id}")
    public List<Question> getQuestionOfQuiz(@PathVariable Long id){
        return service.getQuestionsOfQuiz(id);
    }
}
