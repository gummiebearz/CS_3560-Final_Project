package trivia.scoring.strategy;

import trivia.scoring.event.AnswerSubmittedEvent;

import java.util.Map;

/** Classic mode: a correct answer is worth 1 / 2 / 3 points for easy / medium / hard. */
public class ClassicScoring implements ScoringStrategy {
    private static final Map<String, Integer> POINTS_BY_DIFFICULTY = Map.of(
            "easy", 1,
            "medium", 2,
            "hard", 3);

    @Override
    public int pointsFor(AnswerSubmittedEvent answer) {
        if (!answer.correct()) {
            return 0;
        }
        Integer points = POINTS_BY_DIFFICULTY.get(answer.difficulty());
        if (points == null) {
            throw new IllegalArgumentException("Unknown difficulty: " + answer.difficulty());
        }
        return points;
    }
}
