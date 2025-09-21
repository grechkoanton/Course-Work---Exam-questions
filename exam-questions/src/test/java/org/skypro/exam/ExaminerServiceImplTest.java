package org.skypro.exam;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.exam.domain.Question;
import org.skypro.exam.service.ExaminerServiceImpl;
import org.skypro.exam.service.QuestionService;
import org.springframework.web.server.ResponseStatusException;
import java.util.Collection;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @Test
    public void givenEnoughQuestions_whenGetQuestions_thenReturnRequestedAmount() {
        // given
        when(questionService.getAll()).thenReturn(Set.of(
                new Question("Q1", "A1"),
                new Question("Q2", "A2"),
                new Question("Q3", "A3"),
                new Question("Q4", "A4"),
                new Question("Q5", "A5")
        ));

        // when
        Collection<Question> result = examinerService.getQuestions(3);

        // then
        assertEquals(3, result.size());
        verify(questionService, times(1)).getAll();
    }

    @Test
    public void givenZeroAmount_whenGetQuestions_thenThrowBadRequestException() {
        // given
        int amount = 0;

        // when & then
        assertThrows(ResponseStatusException.class, () -> examinerService.getQuestions(amount));
        verifyNoInteractions(questionService);
    }

    @Test
    public void givenNegativeAmount_whenGetQuestions_thenThrowBadRequestException() {
        // given
        int amount = -1;

        // when & then
        assertThrows(ResponseStatusException.class, () -> examinerService.getQuestions(amount));
        verifyNoInteractions(questionService);
    }

    @Test
    public void givenNotEnoughQuestions_whenGetQuestions_thenThrowBadRequestException() {
        // given
        when(questionService.getAll()).thenReturn(Set.of(
                new Question("Q1", "A1"),
                new Question("Q2", "A2")
        ));

        // when & then
        assertThrows(ResponseStatusException.class, () -> examinerService.getQuestions(5));
        verify(questionService, times(1)).getAll();
    }

    @Test
    public void givenExactAmountOfQuestions_whenGetQuestions_thenReturnAllQuestions() {
        // given
        when(questionService.getAll()).thenReturn(Set.of(
                new Question("Q1", "A1"),
                new Question("Q2", "A2"),
                new Question("Q3", "A3")
        ));

        // when
        Collection<Question> result = examinerService.getQuestions(3);

        // then
        assertEquals(3, result.size());
        verify(questionService, times(1)).getAll();
    }

    @Test
    public void givenQuestions_whenGetQuestions_thenReturnUniqueQuestions() {
        // given
        when(questionService.getAll()).thenReturn(Set.of(
                new Question("Q1", "A1"),
                new Question("Q2", "A2"),
                new Question("Q3", "A3")
        ));

        // when
        Collection<Question> result = examinerService.getQuestions(3);

        // then
        assertEquals(3, result.size());
        assertEquals(3, result.stream().distinct().count()); // Все вопросы уникальны
        verify(questionService, times(1)).getAll();
    }
}
