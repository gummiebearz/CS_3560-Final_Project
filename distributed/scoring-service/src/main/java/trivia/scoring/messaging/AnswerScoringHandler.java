package trivia.scoring.messaging;

import trivia.scoring.board.Scoreboard;
import trivia.scoring.event.AnswerSubmittedEvent;
import trivia.scoring.strategy.ClassicScoring;
import trivia.scoring.strategy.ScoringStrategy;
import trivia.scoring.strategy.StreakScoring;

import java.util.Map;

/** Scores each answer with the strategy the player chose, then records the points. */
public class AnswerScoringHandler extends MessageHandler<AnswerSubmittedEvent> {
    private final Scoreboard scoreboard;
    private final Map<String, ScoringStrategy> strategies = Map.of(
            "classic", new ClassicScoring(),
            "streak", new StreakScoring());

    public AnswerScoringHandler(Scoreboard scoreboard) {
        this.scoreboard = scoreboard;
    }

    @Override
    protected boolean isValid(AnswerSubmittedEvent answer) {
        return answer.gameId() != null && answer.player() != null
                && strategies.containsKey(answer.scoringMode());
    }

    @Override
    protected void process(AnswerSubmittedEvent answer) {
        int points = strategies.get(answer.scoringMode()).pointsFor(answer);
        scoreboard.addPoints(answer.gameId(), answer.player(), answer.scoringMode(), points);
    }
}
