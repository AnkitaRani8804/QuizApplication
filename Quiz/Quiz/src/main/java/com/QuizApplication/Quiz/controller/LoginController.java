package com.QuizApplication.Quiz.controller;

import com.QuizApplication.Quiz.dto.LoginRequest;
import com.QuizApplication.Quiz.entity.QuizQuestion;
import com.QuizApplication.Quiz.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@CrossOrigin(origins = "http://127.0.0.1:5500")  // frontend origin
@RestController
@RequestMapping("/api")
public class LoginController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("/questions")
    public List<QuizQuestion> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    @GetMapping("/questions/{category}")
    public List<QuizQuestion> getQuestionsByCategory(
            @PathVariable String category,
            @RequestParam(defaultValue = "8") int count) {

        List<QuizQuestion> allQuestions = questionService.getQuestionsByCategory(category);

        Collections.shuffle(allQuestions);  // Randomize

        if (count >= allQuestions.size()) {
            return allQuestions;
        } else {
            return allQuestions.subList(0, count);
        }
    }

    @PostMapping(value = "/save", consumes = "application/json", produces = "application/json")
    public QuizQuestion saveQuestion(@RequestBody QuizQuestion question) {
        return questionService.saveQuestion(question);
    }
}
