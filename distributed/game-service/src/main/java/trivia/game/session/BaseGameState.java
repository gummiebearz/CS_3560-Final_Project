package trivia.game.session;

import trivia.game.question.Question;

/** Default for every action: not allowed. Each state overrides only what it allows. */
abstract class BaseGameState implements GameState {

    @Override
    public void start(Game game) {
    }

    @Override
    public Question getCurrentQuestion(Game game) {
        return null;
    }

    @Override
    public boolean submitAnswer(Game game, String answer) {
        return false;
    }
}
