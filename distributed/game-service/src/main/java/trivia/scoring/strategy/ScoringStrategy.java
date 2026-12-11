package trivia.scoring.strategy;

import trivia.scoring.event.AnswerSubmittedEvent;

/** Strategy: one way of turning an answer into points. */
public interface ScoringStrategy {
    int pointsFor(AnswerSubmittedEvent answer);
}
