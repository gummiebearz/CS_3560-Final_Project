package trivia.game.api;

import org.junit.jupiter.api.Test;
import trivia.game.question.MultipleChoiceQuestion;
import trivia.game.question.Question;
import trivia.game.question.TrueFalseQuestion;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OpenTriviaAdapterTest {

    // Strings are URL-encoded, the way Open Trivia DB sends them with encode=url3986
    private final OpenTriviaQuestion multiple = new OpenTriviaQuestion(
            "multiple", "easy", "What%20is%202%2B2%3F", "4", List.of("3", "5", "22"));
    private final OpenTriviaQuestion trueFalse = new OpenTriviaQuestion(
            "boolean", "hard", "Water%20boils%20at%20100%C2%B0C.", "True", List.of("False"));

    @Test
    void fetchQuestionsConvertsEachTypeWithTheRightFactory() {
        OpenTriviaAdapter adapter = new OpenTriviaAdapter(
                amount -> new OpenTriviaResponse(0, List.of(multiple, trueFalse)));

        List<Question> questions = adapter.fetchQuestions(2);

        assertInstanceOf(MultipleChoiceQuestion.class, questions.get(0));
        assertInstanceOf(TrueFalseQuestion.class, questions.get(1));
    }

    @Test
    void fetchQuestionsDecodesTextAndKeepsDifficulty() {
        OpenTriviaAdapter adapter = new OpenTriviaAdapter(
                amount -> new OpenTriviaResponse(0, List.of(multiple, trueFalse)));

        List<Question> questions = adapter.fetchQuestions(2);

        assertEquals("What is 2+2?", questions.get(0).getText());
        assertEquals("Water boils at 100°C.", questions.get(1).getText());
        assertEquals("hard", questions.get(1).getDifficulty());
        assertTrue(questions.get(0).isCorrect("4"));
    }

    @Test
    void fetchQuestionsAsksApiForTheRequestedAmount() {
        int[] requested = new int[1];
        OpenTriviaAdapter adapter = new OpenTriviaAdapter(amount -> {
            requested[0] = amount;
            return new OpenTriviaResponse(0, List.of());
        });

        adapter.fetchQuestions(3);

        assertEquals(3, requested[0]);
    }

    @Test
    void fetchQuestionsThrowsForUnknownType() {
        OpenTriviaQuestion unknown = new OpenTriviaQuestion("essay", "easy", "Why%3F", "Because", List.of());
        OpenTriviaAdapter adapter = new OpenTriviaAdapter(amount -> new OpenTriviaResponse(0, List.of(unknown)));

        assertThrows(IllegalArgumentException.class, () -> adapter.fetchQuestions(1));
    }

    @Test
    void fetchQuestionsThrowsWhenApiReportsAnError() {
        // Open Trivia DB uses response_code 5 for "too many requests"
        OpenTriviaAdapter adapter = new OpenTriviaAdapter(amount -> new OpenTriviaResponse(5, List.of()));

        assertThrows(IllegalStateException.class, () -> adapter.fetchQuestions(3));
    }
}
