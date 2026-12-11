package trivia.game.session;

import org.junit.jupiter.api.Test;
import trivia.game.question.Question;
import trivia.game.question.TrueFalseQuestion;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    private final Question first = new TrueFalseQuestion("Q1", "easy", "True");
    private final Question second = new TrueFalseQuestion("Q2", "hard", "False");

    @Test
    void newGameIsWaitingWithIdAndPlayer() {
        Game game = new Game("g1", "Vivian", List.of(first, second));

        assertEquals("g1", game.getId());
        assertEquals("Vivian", game.getPlayer());
        assertEquals("Waiting", game.getStatus());
    }

    @Test
    void gameGoesThroughEveryQuestionThenFinishes() {
        Game game = new Game("g1", "Vivian", List.of(first, second));

        game.start();
        assertEquals("InProgress", game.getStatus());
        assertSame(first, game.getCurrentQuestion());

        assertTrue(game.submitAnswer("True"));
        assertSame(second, game.getCurrentQuestion());

        assertFalse(game.submitAnswer("True"));
        assertEquals("Finished", game.getStatus());
    }
}
