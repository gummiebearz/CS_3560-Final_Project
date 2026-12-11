package trivia.game.session;

import trivia.game.question.Question;

class InProgressState extends BaseGameState {

    @Override
    public String getName() {
        return "InProgress";
    }

    @Override
    public Question getCurrentQuestion(Game game) {
        return game.questionAtCurrentIndex();
    }

    @Override
    public boolean submitAnswer(Game game, String answer) {
        boolean correct = game.questionAtCurrentIndex().isCorrect(answer);
        if (correct) {
            game.recordCorrectAnswer();
        } else {
            game.recordWrongAnswer();
        }
        game.moveToNextQuestion();
        if (!game.hasLivesLeft() || !game.hasCurrentQuestion()) {
            game.setState(new GameOverState());
        }
        return correct;
    }
}
