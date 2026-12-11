package trivia.game.session;

import org.junit.jupiter.api.Test;
import trivia.game.question.Question;
import trivia.game.question.TrueFalseQuestion;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InProgressStateTest {
    private final InProgressState state = new InProgressState();
    private final Question first = new TrueFalseQuestion("Q1", "easy", "True");
    private final Question second = new TrueFalseQuestion("Q2", "easy", "False");

    @Test
    void getNameReturnsInProgress() {
        assertEquals("InProgress", state.getName());
    }

    @Test
    void getCurrentQuestionReturnsQuestionAtCurrentIndex() {
        Game game = new Game("g1", "Vivian", List.of(first, second));

        assertSame(first, state.getCurrentQuestion(game));
    }

    @Test
    void submitAnswerReturnsResultAndMovesToNextQuestion() {
        Game game = new Game("g1", "Vivian", List.of(first, second));
        game.setState(state);

        assertTrue(state.submitAnswer(game, "True"));

        assertSame(second, game.getCurrentQuestion());
        assertEquals("InProgress", game.getStatus());
    }

    @Test
    void submitAnswerOnLastQuestionFinishesGame() {
        Game game = new Game("g1", "Vivian", List.of(first));
        game.setState(state);

        state.submitAnswer(game, "False");

        assertEquals("Finished", game.getStatus());
    }

    @Test
    void startThrows() {
        Game game = new Game("g1", "Vivian", List.of(first));

        assertThrows(IllegalStateException.class, () -> state.start(game));
    }
}
