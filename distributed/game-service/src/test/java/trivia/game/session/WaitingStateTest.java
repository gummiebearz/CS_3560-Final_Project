package trivia.game.session;

import org.junit.jupiter.api.Test;
import trivia.game.question.TrueFalseQuestion;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WaitingStateTest {
    private final WaitingState state = new WaitingState();
    private final Game game = new Game("g1", "Vivian", "classic",
            List.of(new TrueFalseQuestion("Q1", "easy", "True")));

    @Test
    void getNameReturnsWaiting() {
        assertEquals("Waiting", state.getName());
    }

    @Test
    void startMovesGameToInProgress() {
        game.setState(state);

        state.start(game);

        assertEquals("InProgress", game.getStatus());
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
