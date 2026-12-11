package trivia.scoring.messaging;

import trivia.scoring.board.Scoreboard;
import trivia.scoring.event.AnswerSubmittedEvent;

/** Scores each answer with the strategy the player chose, then records the points. */
public class AnswerScoringHandler extends MessageHandler<AnswerSubmittedEvent> {

    public AnswerScoringHandler(Scoreboard scoreboard) {
    }

    @Override
    protected boolean isValid(AnswerSubmittedEvent answer) {
        return false;
    }

    @Override
    protected void process(AnswerSubmittedEvent answer) {
    }
}
