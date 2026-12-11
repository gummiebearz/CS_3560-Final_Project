package trivia.game.session;

import org.junit.jupiter.api.Test;
import trivia.game.question.Question;
import trivia.game.question.TrueFalseQuestion;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    private final Question trueAnswer = new TrueFalseQuestion("Q1", "easy", "True");
    private final Question falseAnswer = new TrueFalseQuestion("Q2", "hard", "False");

    @Test
    void newGameIsWaitingWithThreeLivesAndNoStreak() {
        Game game = new Game("g1", "Vivian", "streak", List.of(trueAnswer));

        assertEquals("g1", game.getId());
        assertEquals("Vivian", game.getPlayer());
        assertEquals("streak", game.getScoringMode());
        assertEquals("Waiting", game.getStatus());
        assertEquals(3, game.getLives());
        assertEquals(0, game.getStreak());
    }

    @Test
    void correctAnswersBuildStreakAndWrongAnswerResetsItAndCostsALife() {
        Game game = new Game("g1", "Vivian", "classic", List.of(trueAnswer, trueAnswer, trueAnswer, trueAnswer));
        game.start();

        assertTrue(game.submitAnswer("True"));
        assertTrue(game.submitAnswer("True"));
        assertEquals(2, game.getStreak());
        assertEquals(3, game.getLives());

        assertFalse(game.submitAnswer("False"));
        assertEquals(0, game.getStreak());
        assertEquals(2, game.getLives());
    }

    @Test
    void gameIsOverWhenLivesRunOutEvenWithQuestionsLeft() {
        Game game = new Game("g1", "Vivian", "classic",
                List.of(trueAnswer, trueAnswer, trueAnswer, trueAnswer));
        game.start();

        game.submitAnswer("False");
        game.submitAnswer("False");
        assertEquals("InProgress", game.getStatus());

        game.submitAnswer("False");
        assertEquals(0, game.getLives());
        assertEquals("GameOver", game.getStatus());
    }

    @Test
    void gameIsOverWhenQuestionsRunOut() {
        Game game = new Game("g1", "Vivian", "classic", List.of(trueAnswer, falseAnswer));

        game.start();
        assertSame(trueAnswer, game.getCurrentQuestion());
        game.submitAnswer("True");
        assertSame(falseAnswer, game.getCurrentQuestion());
        game.submitAnswer("False");

        assertEquals("GameOver", game.getStatus());
        assertEquals(3, game.getLives());
    }
}
