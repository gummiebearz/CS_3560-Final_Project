package trivia.game.session;

import trivia.game.question.Question;

class InProgressState extends BaseGameState {

    @Override
    public String getName() {
        return "";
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
