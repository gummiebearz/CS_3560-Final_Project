package trivia.game.question;

import java.util.List;

public class TrueFalseQuestionFactory extends QuestionFactory {

    @Override
    public Question createQuestion(String text, String difficulty,
                                   String correctAnswer, List<String> incorrectAnswers) {
        return new TrueFalseQuestion(text, difficulty, correctAnswer);
    }
}
