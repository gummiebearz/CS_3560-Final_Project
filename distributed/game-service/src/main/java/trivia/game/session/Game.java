package trivia.game.session;

import trivia.game.question.Question;

import java.util.List;

/** State context: one player's game of trivia questions. */
public class Game {

    public Game(String id, String player, List<Question> questions) {
    }

    public String getId() {
        return "";
    }

    public String getPlayer() {
        return "";
    }

    public String getStatus() {
        return "";
    }

    public void start() {
    }

    public Question getCurrentQuestion() {
        return null;
    }

    public boolean submitAnswer(String answer) {
        return false;
    }

    void setState(GameState state) {
    }

    Question questionAtCurrentIndex() {
        return null;
    }

    void moveToNextQuestion() {
    }

    boolean hasCurrentQuestion() {
        return false;
    }
}
