package trivia.game.question;

import java.util.List;

/** Product of the Factory Method. */
public abstract class Question {
    private final String text;
    private final String difficulty;
    private final String correctAnswer;

    protected Question(String text, String difficulty, String correctAnswer) {
        this.text = text;
        this.difficulty = difficulty;
        this.correctAnswer = correctAnswer;
    }

    public String getText() {
        return text;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public boolean isCorrect(String answer) {
        return correctAnswer.equalsIgnoreCase(answer.trim());
    }

    public abstract List<String> getChoices();
}
