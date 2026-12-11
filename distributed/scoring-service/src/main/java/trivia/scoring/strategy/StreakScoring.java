package trivia.scoring.strategy;

import trivia.scoring.event.AnswerSubmittedEvent;

/** Streak mode: a correct answer is worth the current streak (1, 2, 3, ...). */
public class StreakScoring implements ScoringStrategy {

    @Override
    public int pointsFor(AnswerSubmittedEvent answer) {
        return answer.correct() ? answer.streak() : 0;
    }
}
