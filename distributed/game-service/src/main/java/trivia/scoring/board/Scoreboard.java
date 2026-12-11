package trivia.scoring.board;

import java.util.List;

/** Scores owned by scoring-service: one entry per game. */
public class Scoreboard {

    public void addPoints(String gameId, String player, String scoringMode, int points) {
    }

    public List<ScoreEntry> getLeaderboard() {
        return List.of();
    }
}
