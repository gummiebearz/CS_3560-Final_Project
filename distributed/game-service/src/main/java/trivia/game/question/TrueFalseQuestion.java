package trivia.game.question;

import java.util.List;

public class TrueFalseQuestion extends Question {

    public TrueFalseQuestion(String text, String difficulty, String correctAnswer) {
        super(text, difficulty, correctAnswer);
    }

    @Override
    public List<String> getChoices() {
        return List.of("True", "False");
    }
}
