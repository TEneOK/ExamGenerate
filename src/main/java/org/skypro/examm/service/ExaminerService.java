package org.skypro.examm.service;

import org.skypro.examm.model.Question;

import java.util.Collection;

public interface ExaminerService {
    Collection<Question> getQuestions(int amount);
}