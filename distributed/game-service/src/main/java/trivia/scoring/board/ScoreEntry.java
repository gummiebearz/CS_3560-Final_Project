package trivia.scoring.board;

public record ScoreEntry(String gameId, String player, String scoringMode, int points) {
}
