package trivia.game.web;

import trivia.game.session.Game;

public record GameResponse(String id, String player, String scoringMode, String status, int lives, int streak) {

    public static GameResponse from(Game game) {
        return new GameResponse(game.getId(), game.getPlayer(), game.getScoringMode(),
                game.getStatus(), game.getLives(), game.getStreak());
    }
}
