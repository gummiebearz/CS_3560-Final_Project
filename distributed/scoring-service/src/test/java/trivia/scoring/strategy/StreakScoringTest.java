package trivia.scoring.strategy;

import org.junit.jupiter.api.Test;
import trivia.scoring.event.AnswerSubmittedEvent;

import static org.junit.jupiter.api.Assertions.*;

class StreakScoringTest {
    private final StreakScoring scoring = new StreakScoring();

    @Test
    void correctAnswerScoresCurrentStreakAndWrongAnswerScoresZero() {
        assertEquals(4, scoring.pointsFor(new AnswerSubmittedEvent("g1", "Vivian", "streak", "easy", true, 4, 3)));
        assertEquals(0, scoring.pointsFor(new AnswerSubmittedEvent("g1", "Vivian", "streak", "hard", false, 0, 2)));
    }
}
