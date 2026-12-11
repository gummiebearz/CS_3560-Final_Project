package trivia.game.question;

import java.util.List;

public class MultipleChoiceQuestion extends Question {

    public MultipleChoiceQuestion(String text, String difficulty, String correctAnswer, List<String> incorrectAnswers) {
        super(text, difficulty, correctAnswer);
    }

    @Override
    public List<String> getChoices() {
        return List.of();
    }
}
