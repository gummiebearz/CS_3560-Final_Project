package trivia.game.question;

import java.util.ArrayList;
import java.util.List;

public class MultipleChoiceQuestion extends Question {
    private final List<String> choices;

    public MultipleChoiceQuestion(String text, String difficulty, String correctAnswer, List<String> incorrectAnswers) {
        super(text, difficulty, correctAnswer);
        List<String> all = new ArrayList<>(incorrectAnswers);
        all.add(correctAnswer);
        all.sort(String::compareTo);
        this.choices = List.copyOf(all);
    }

    @Override
    public List<String> getChoices() {
        return choices;
    }
}
