package trivia.game.session;

import trivia.game.question.Question;

/** State: what a game allows depends on its current status. */
interface GameState {
    String getName();

    void start(Game game);

    Question getCurrentQuestion(Game game);

    boolean submitAnswer(Game game, String answer);
}
