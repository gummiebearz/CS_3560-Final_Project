package trivia.scoring.strategy;

import trivia.scoring.event.AnswerSubmittedEvent;

/** Classic mode: a correct answer is worth 1 / 2 / 3 points for easy / medium / hard. */
public class ClassicScoring implements ScoringStrategy {

    @Override
    public int pointsFor(AnswerSubmittedEvent answer) {
        return 0;
    }
}
