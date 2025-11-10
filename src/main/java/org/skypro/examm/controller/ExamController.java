package org.skypro.examm.controller;

import org.skypro.exam.model.Question;
import org.skypro.exam.service.ExaminerService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/exam")
public class ExamController {
    private final ExaminerService examinerService;

    public ExamController(ExaminerService examinerService) {
        this.examinerService = examinerService;
    }

    @GetMapping("/get/{amount}")
    public List<Map<String, String>> getQuestions(@PathVariable int amount) {
        Collection<Question> questions = examinerService.getQuestions(amount);

        return questions.stream()
                .map(question -> {
                    Map<String, String> qa = new HashMap<>();
                    qa.put("вопрос", question.getQuestion());
                    qa.put("ответ", question.getAnswer());
                    return qa;
                })
                .collect(Collectors.toList());
    }
}