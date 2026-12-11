package trivia.scoring.board;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Scores owned by scoring-service: one entry per game. */
public class Scoreboard {
    private final Map<String, ScoreEntry> entries = new ConcurrentHashMap<>();

    public void addPoints(String gameId, String player, String scoringMode, int points) {
        entries.merge(gameId, new ScoreEntry(gameId, player, scoringMode, points),
                (current, added) -> new ScoreEntry(gameId, player, scoringMode, current.points() + added.points()));
    }

    public List<ScoreEntry> getLeaderboard() {
        List<ScoreEntry> leaderboard = new ArrayList<>(entries.values());
        leaderboard.sort(Comparator.comparingInt(ScoreEntry::points).reversed());
        return leaderboard;
    }
}
