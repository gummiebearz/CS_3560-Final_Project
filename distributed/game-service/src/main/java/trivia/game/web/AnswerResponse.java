package trivia.game.web;

import trivia.game.session.Game;

public record AnswerResponse(boolean correct, String status, int lives, int streak) {

    public static AnswerResponse from(boolean correct, Game game) {
        return new AnswerResponse(correct, game.getStatus(), game.getLives(), game.getStreak());
    }
}
