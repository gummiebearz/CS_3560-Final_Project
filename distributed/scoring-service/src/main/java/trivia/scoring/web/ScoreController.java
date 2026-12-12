package trivia.scoring.web;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import trivia.scoring.board.ScoreEntry;
import trivia.scoring.board.Scoreboard;

import java.util.List;

/** Read-only endpoint: scores live here, so only scoring-service can answer for them. */
@RestController
public class ScoreController {
    private final Scoreboard scoreboard;

    public ScoreController(Scoreboard scoreboard) {
        this.scoreboard = scoreboard;
    }

    @CrossOrigin(origins = "*")
    @GetMapping("/scores")
    public List<ScoreEntry> getLeaderboard() {
        return scoreboard.getLeaderboard();
    }
}
