package trivia.scoring.strategy;

import trivia.scoring.event.AnswerSubmittedEvent;

/** Classic mode: a correct answer is worth 1 / 2 / 3 points for easy / medium / hard. */
public class ClassicScoring implements ScoringStrategy {

    @Override
    public int pointsFor(AnswerSubmittedEvent answer) {
        if (!answer.correct()) {
            return 0;
        }
        return switch (answer.difficulty()) {
            case "easy" -> 1;
            case "medium" -> 2;
            case "hard" -> 3;
            default -> throw new IllegalArgumentException("Unknown difficulty: " + answer.difficulty());
        };
    }
}
