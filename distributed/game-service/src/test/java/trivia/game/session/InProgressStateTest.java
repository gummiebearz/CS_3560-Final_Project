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

    private Game gameWith(Question... questions) {
        Game game = new Game("g1", "Vivian", "classic", List.of(questions));
        game.setState(state);
        return game;
    }

    @Test
    void getNameReturnsInProgress() {
        assertEquals("InProgress", state.getName());
    }

    @Test
    void getCurrentQuestionReturnsQuestionAtCurrentIndex() {
        assertSame(first, state.getCurrentQuestion(gameWith(first, second)));
    }

    @Test
    void correctAnswerAddsToStreakAndMovesToNextQuestion() {
        Game game = gameWith(first, second);

        assertTrue(state.submitAnswer(game, "True"));

        assertEquals(1, game.getStreak());
        assertSame(second, game.getCurrentQuestion());
        assertEquals("InProgress", game.getStatus());
    }

    @Test
    void wrongAnswerCostsALifeAndResetsStreak() {
        Game game = gameWith(first, second);
        state.submitAnswer(game, "True");

        assertFalse(state.submitAnswer(game, "True"));

        assertEquals(0, game.getStreak());
        assertEquals(2, game.getLives());
    }

    @Test
    void answeringLastQuestionEndsGame() {
        Game game = gameWith(first);

        state.submitAnswer(game, "True");

        assertEquals("GameOver", game.getStatus());
    }

    @Test
    void startThrows() {
        assertThrows(IllegalStateException.class, () -> state.start(gameWith(first)));
    }
}
