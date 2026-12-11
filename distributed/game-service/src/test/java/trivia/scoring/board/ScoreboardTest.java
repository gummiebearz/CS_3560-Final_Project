package trivia.scoring.board;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScoreboardTest {

    @Test
    void addPointsAddsUpPerGame() {
        Scoreboard scoreboard = new Scoreboard();
        assertEquals(List.of(), scoreboard.getLeaderboard());

        scoreboard.addPoints("g1", "Vivian", "classic", 2);
        scoreboard.addPoints("g1", "Vivian", "classic", 3);

        assertEquals(List.of(new ScoreEntry("g1", "Vivian", "classic", 5)), scoreboard.getLeaderboard());
    }

    @Test
    void getLeaderboardSortsHighestFirst() {
        Scoreboard scoreboard = new Scoreboard();
        scoreboard.addPoints("g1", "Vivian", "classic", 2);
        scoreboard.addPoints("g2", "Hugo", "streak", 6);
        scoreboard.addPoints("g3", "Ana", "classic", 4);

        List<String> players = scoreboard.getLeaderboard().stream().map(ScoreEntry::player).toList();

        assertEquals(List.of("Hugo", "Ana", "Vivian"), players);
    }
}
