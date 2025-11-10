package org.skypro.examm.controller;

import org.skypro.exam.model.Question;
import org.skypro.exam.service.JavaQuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {

    private final JavaQuestionService javaQuestionService;

    public JavaQuestionController(JavaQuestionService javaQuestionService) {
        this.javaQuestionService = javaQuestionService;
    }

    @GetMapping("/add")
    public Question addQuestion(@RequestParam String question,
                                @RequestParam String answer) {
        return javaQuestionService.add(question, answer);
    }

    @GetMapping("/remove")
    public Question removeQuestion(@RequestParam String question,
                                   @RequestParam String answer) {
        Question questionToRemove = new Question(question, answer);
        Question removed = javaQuestionService.remove(questionToRemove);
        if (removed == null) {
            throw new IllegalArgumentException("Вопрос не был найден");
        }
        return removed;
    }

    @GetMapping()
    public Collection<Question> getAllQuestions() {
        return javaQuestionService.getAll();
    }
}