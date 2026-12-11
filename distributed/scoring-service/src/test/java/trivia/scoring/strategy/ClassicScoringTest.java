package trivia.scoring.strategy;

import org.junit.jupiter.api.Test;
import trivia.scoring.event.AnswerSubmittedEvent;

import static org.junit.jupiter.api.Assertions.*;

class ClassicScoringTest {
    private final ClassicScoring scoring = new ClassicScoring();

    private AnswerSubmittedEvent answer(String difficulty, boolean correct) {
        return new AnswerSubmittedEvent("g1", "Vivian", "classic", difficulty, correct, 0, 3);
    }

    @Test
    void correctAnswerScoresByDifficultyAndWrongAnswerScoresZero() {
        assertEquals(1, scoring.pointsFor(answer("easy", true)));
        assertEquals(2, scoring.pointsFor(answer("medium", true)));
        assertEquals(3, scoring.pointsFor(answer("hard", true)));
        assertEquals(0, scoring.pointsFor(answer("hard", false)));
    }

    @Test
    void unknownDifficultyThrows() {
        assertThrows(IllegalArgumentException.class, () -> scoring.pointsFor(answer("extreme", true)));
    }
}
