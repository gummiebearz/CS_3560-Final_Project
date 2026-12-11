package trivia.game.question;

import java.util.List;

/** Product of the Factory Method. */
public abstract class Question {

    protected Question(String text, String difficulty, String correctAnswer) {
    }

    public String getText() {
        return "";
    }

    public String getDifficulty() {
        return "";
    }

    public boolean isCorrect(String answer) {
        return false;
    }

    public abstract List<String> getChoices();
}
