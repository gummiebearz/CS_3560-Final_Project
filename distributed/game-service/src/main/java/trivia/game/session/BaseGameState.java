package trivia.game.session;

import trivia.game.question.Question;

/** Default for every action: not allowed. Each state overrides only what it allows. */
abstract class BaseGameState implements GameState {

    @Override
    public void start(Game game) {
        throw notAllowed("start");
    }

    @Override
    public Question getCurrentQuestion(Game game) {
        throw notAllowed("get a question from");
    }

    @Override
    public boolean submitAnswer(Game game, String answer) {
        throw notAllowed("answer");
    }

    private IllegalStateException notAllowed(String action) {
        return new IllegalStateException("Cannot " + action + " a game that is " + getName());
    }
}
