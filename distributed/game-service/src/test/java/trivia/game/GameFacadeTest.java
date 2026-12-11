package trivia.game;

import org.junit.jupiter.api.Test;
import trivia.game.event.AnswerSubmittedEvent;
import trivia.game.question.Question;
import trivia.game.question.TrueFalseQuestion;
import trivia.game.session.Game;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class GameFacadeTest {
    private final List<Question> questions = List.of(
            new TrueFalseQuestion("Q1", "easy", "True"),
            new TrueFalseQuestion("Q2", "medium", "False"),
            new TrueFalseQuestion("Q3", "hard", "True"));
    private final List<Integer> requestedAmounts = new ArrayList<>();
    private final List<AnswerSubmittedEvent> published = new ArrayList<>();
    private final GameFacade facade = new GameFacade(
            amount -> {
                requestedAmounts.add(amount);
                return questions;
            },
            published::add);

    @Test
    void createGameFetchesTenQuestionsAndWaits() {
        Game game = facade.createGame("Vivian", "classic");

        assertEquals(List.of(10), requestedAmounts);
        assertEquals("Vivian", game.getPlayer());
        assertEquals("classic", game.getScoringMode());
        assertEquals("Waiting", game.getStatus());
    }

    @Test
    void createGameRejectsUnknownScoringMode() {
        assertThrows(IllegalArgumentException.class, () -> facade.createGame("Vivian", "weighted"));
    }

    @Test
    void startGameMovesGameToInProgress() {
        Game game = facade.createGame("Vivian", "classic");

        assertEquals("InProgress", facade.startGame(game.getId()).getStatus());
    }

    @Test
    void getCurrentQuestionReturnsFirstQuestionAfterStart() {
        Game game = facade.createGame("Vivian", "classic");
        facade.startGame(game.getId());

        assertEquals("Q1", facade.getCurrentQuestion(game.getId()).getText());
    }

    @Test
    void submitAnswerReturnsWhetherAnswerIsCorrect() {
        Game game = facade.createGame("Vivian", "classic");
        facade.startGame(game.getId());

        assertTrue(facade.submitAnswer(game.getId(), "True"));
        assertFalse(facade.submitAnswer(game.getId(), "True"));
    }

    @Test
    void submitAnswerPublishesEventWithModeStreakAndLives() {
        Game game = facade.createGame("Vivian", "streak");
        facade.startGame(game.getId());
        facade.submitAnswer(game.getId(), "True");

        facade.submitAnswer(game.getId(), "True");

        assertEquals(2, published.size());
        AnswerSubmittedEvent wrong = published.get(1);
        assertEquals(game.getId(), wrong.getGameId());
        assertEquals("Vivian", wrong.getPlayer());
        assertEquals("streak", wrong.getScoringMode());
        assertEquals("medium", wrong.getDifficulty());
        assertFalse(wrong.isCorrect());
        assertEquals(0, wrong.getStreak());
        assertEquals(2, wrong.getLivesLeft());
        assertEquals(1, published.get(0).getStreak());
    }

    @Test
    void submitAnswerBeforeStartThrowsAndPublishesNothing() {
        Game game = facade.createGame("Vivian", "classic");

        assertThrows(IllegalStateException.class, () -> facade.submitAnswer(game.getId(), "True"));
        assertEquals(List.of(), published);
    }

    @Test
    void getGameThrowsForUnknownId() {
        assertThrows(NoSuchElementException.class, () -> facade.getGame("missing"));
    }
}
