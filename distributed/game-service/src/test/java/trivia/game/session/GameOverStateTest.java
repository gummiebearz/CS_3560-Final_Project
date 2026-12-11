package trivia.game.session;

import org.junit.jupiter.api.Test;
import trivia.game.question.TrueFalseQuestion;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameOverStateTest {
    private final GameOverState state = new GameOverState();
    private final Game game = new Game("g1", "Vivian", "classic",
            List.of(new TrueFalseQuestion("Q1", "easy", "True")));

    @Test
    void getNameReturnsGameOver() {
        assertEquals("GameOver", state.getName());
    }

    @Test
    void startThrows() {
        assertThrows(IllegalStateException.class, () -> state.start(game));
    }

    @Test
    void getCurrentQuestionThrows() {
        assertThrows(IllegalStateException.class, () -> state.getCurrentQuestion(game));
    }

    @Test
    void submitAnswerThrows() {
        assertThrows(IllegalStateException.class, () -> state.submitAnswer(game, "True"));
    }
}
