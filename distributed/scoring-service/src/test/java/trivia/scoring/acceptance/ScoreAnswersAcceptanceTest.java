package trivia.scoring.acceptance;

import org.junit.jupiter.api.Test;
import trivia.scoring.board.ScoreEntry;
import trivia.scoring.board.Scoreboard;
import trivia.scoring.event.AnswerSubmittedEvent;
import trivia.scoring.messaging.AnswerScoringHandler;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** Answers arriving from game-service are scored by each game's mode and ranked on the leaderboard. */
class ScoreAnswersAcceptanceTest {

    @Test
    void answersFromTwoGamesEndUpRankedOnTheLeaderboard() {
        Scoreboard scoreboard = new Scoreboard();
        AnswerScoringHandler handler = new AnswerScoringHandler(scoreboard);

        // Given a classic game: hard right (3), easy wrong (0), medium right (2) = 5
        handler.handle(new AnswerSubmittedEvent("g1", "Vivian", "classic", "hard", true, 1, 3));
        handler.handle(new AnswerSubmittedEvent("g1", "Vivian", "classic", "easy", false, 0, 2));
        handler.handle(new AnswerSubmittedEvent("g1", "Vivian", "classic", "medium", true, 1, 2));

        // And a streak game: right, right, right = 1 + 2 + 3 = 6
        handler.handle(new AnswerSubmittedEvent("g2", "Hugo", "streak", "easy", true, 1, 3));
        handler.handle(new AnswerSubmittedEvent("g2", "Hugo", "streak", "easy", true, 2, 3));
        handler.handle(new AnswerSubmittedEvent("g2", "Hugo", "streak", "easy", true, 3, 3));

        // Then the leaderboard ranks the streak game first
        assertEquals(List.of(
                        new ScoreEntry("g2", "Hugo", "streak", 6),
                        new ScoreEntry("g1", "Vivian", "classic", 5)),
                scoreboard.getLeaderboard());
    }
}
