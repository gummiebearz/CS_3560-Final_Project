package trivia.game;

import trivia.game.event.AnswerPublisher;
import trivia.game.question.Question;
import trivia.game.question.QuestionSource;
import trivia.game.session.Game;

import java.util.List;

/** Facade: the single entry point the REST controller uses. */
public class GameFacade {

    public GameFacade(QuestionSource questionSource, AnswerPublisher publisher) {
    }

    public Game createGame(String player, String scoringMode) {
        return new Game("", "", "", List.of());
    }

    public Game startGame(String gameId) {
        return new Game("", "", "", List.of());
    }

    public Question getCurrentQuestion(String gameId) {
        return null;
    }

    public boolean submitAnswer(String gameId, String answer) {
        return false;
    }

    public Game getGame(String gameId) {
        return new Game("", "", "", List.of());
    }
}
