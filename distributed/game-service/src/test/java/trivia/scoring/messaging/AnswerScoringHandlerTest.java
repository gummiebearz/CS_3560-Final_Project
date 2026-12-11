package trivia.scoring.messaging;

import org.junit.jupiter.api.Test;
import trivia.scoring.board.ScoreEntry;
import trivia.scoring.board.Scoreboard;
import trivia.scoring.event.AnswerSubmittedEvent;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AnswerScoringHandlerTest {
    private final Scoreboard scoreboard = new Scoreboard();
    private final AnswerScoringHandler handler = new AnswerScoringHandler(scoreboard);

    @Test
    void classicAnswerIsScoredByDifficulty() {
        assertTrue(handler.handle(new AnswerSubmittedEvent("g1", "Vivian", "classic", "hard", true, 1, 3)));

        assertEquals(List.of(new ScoreEntry("g1", "Vivian", "classic", 3)), scoreboard.getLeaderboard());
    }

    @Test
    void streakAnswerIsScoredByStreak() {
        assertTrue(handler.handle(new AnswerSubmittedEvent("g1", "Vivian", "streak", "hard", true, 2, 3)));

        assertEquals(List.of(new ScoreEntry("g1", "Vivian", "streak", 2)), scoreboard.getLeaderboard());
    }

    @Test
    void unknownScoringModeIsRejectedAndNotScored() {
        assertFalse(handler.handle(new AnswerSubmittedEvent("g1", "Vivian", "weighted", "hard", true, 2, 3)));

        assertEquals(List.of(), scoreboard.getLeaderboard());
    }

    @Test
    void messageWithoutPlayerIsRejected() {
        assertFalse(handler.handle(new AnswerSubmittedEvent("g1", null, "classic", "easy", true, 1, 3)));
    }

    @Test
    void nullMessageIsRejected() {
        assertFalse(handler.handle(null));
    }
}
