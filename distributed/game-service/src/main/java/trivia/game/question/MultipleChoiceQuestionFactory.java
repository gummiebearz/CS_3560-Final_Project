package trivia.game.question;

import java.util.List;

public class MultipleChoiceQuestionFactory extends QuestionFactory {

    @Override
    public Question createQuestion(String text, String difficulty,
                                   String correctAnswer, List<String> incorrectAnswers) {
        return new MultipleChoiceQuestion(text, difficulty, correctAnswer, incorrectAnswers);
    }
}
