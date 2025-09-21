package org.skypro.exam.service;

import org.skypro.exam.domain.Question;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        if (amount <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Сумма должна быть положительной");
        }

        Collection<Question> allQuestions = questionService.getAll();

        if (amount > allQuestions.size()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Запрошенное количество вопросов превышает доступное. Доступно: " +
                            allQuestions.size() + ", запросилось: " + amount);
        }

        // Создаем список всех вопросов для удобства работы
        List<Question> questionList = new ArrayList<>(allQuestions);
        Collections.shuffle(questionList); // Перемешиваем вопросы

        // Формируем коллекцию уникальных вопросов
        Set<Question> uniqueQuestions = new HashSet<>();
        for (int i = 0; i < amount && i < questionList.size(); i++) {
            uniqueQuestions.add(questionList.get(i));
        }
        return uniqueQuestions;
    }
}
