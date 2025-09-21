package org.skypro.exam;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.exam.domain.Question;
import org.skypro.exam.service.JavaQuestionService;
import java.util.Collection;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class JavaQuestionServiceTest {

    @InjectMocks
    private JavaQuestionService javaQuestionService;

    @Test
    public void givenEmptyService_whenAddQuestion_thenReturnAddedQuestion() {
        // given
        String questionText = "Test question";
        String answerText = "Test answer";

        // when
        Question result = javaQuestionService.add(questionText, answerText);

        // then
        assertNotNull(result);
        assertEquals(questionText, result.getQuestion());
        assertEquals(answerText, result.getAnswer());
        assertTrue(javaQuestionService.getAll().contains(result));
    }

    @Test
    public void givenEmptyService_whenAddQuestionObject_thenReturnAddedQuestion() {
        // given
        Question question = new Question("Test question", "Test answer");

        // when
        Question result = javaQuestionService.add(question);

        // then
        assertEquals(question, result);
        assertTrue(javaQuestionService.getAll().contains(question));
    }

    @Test
    public void givenServiceWithQuestion_whenRemoveQuestion_thenReturnRemovedQuestion() {
        // given
        Question question = javaQuestionService.add("Test question", "Test answer");

        // when
        Question result = javaQuestionService.remove(question);

        // then
        assertEquals(question, result);
        assertFalse(javaQuestionService.getAll().contains(question));
    }

    @Test
    public void givenServiceWithoutQuestion_whenRemoveQuestion_thenThrowException() {
        // given
        Question question = new Question("Non-existent", "Question");

        // when & then
        assertThrows(RuntimeException.class, () -> javaQuestionService.remove(question));
    }

    @Test
    public void givenEmptyService_whenGetAllQuestions_thenReturnEmptyCollection() {
        // given - сервис пуст

        // when
        Collection<Question> result = javaQuestionService.getAll();

        // then
        assertTrue(result.isEmpty());
    }

    @Test
    public void givenServiceWithQuestions_whenGetAllQuestions_thenReturnAllQuestions() {
        // given
        Question q1 = javaQuestionService.add("Q1", "A1");
        Question q2 = javaQuestionService.add("Q2", "A2");

        // when
        Collection<Question> result = javaQuestionService.getAll();

        // then
        assertEquals(2, result.size());
        assertTrue(result.contains(q1));
        assertTrue(result.contains(q2));
    }

    @Test
    public void givenServiceWithQuestions_whenGetRandomQuestion_thenReturnRandomQuestion() {
        // given
        javaQuestionService.add("Q1", "A1");
        javaQuestionService.add("Q2", "A2");

        // when
        Question result = javaQuestionService.getRandomQuestion();

        // then
        assertNotNull(result);
        assertTrue(result.getQuestion().equals("Q1") || result.getQuestion().equals("Q2"));
    }

    @Test
    public void givenEmptyService_whenGetRandomQuestion_thenThrowException() {
        // given - сервис пуст

        // when & then
        assertThrows(RuntimeException.class, () -> javaQuestionService.getRandomQuestion());
    }

    @Test
    public void givenServiceWithDuplicateQuestion_whenAddQuestion_thenIgnoreDuplicate() {
        // given
        Question q1 = javaQuestionService.add("Q1", "A1");

        // when
        Question q2 = javaQuestionService.add("Q1", "A1");

        // then
        assertEquals(1, javaQuestionService.getAll().size());
        assertEquals(q1, q2);
    }
}
