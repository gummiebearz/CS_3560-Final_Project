package trivia.game.question;

import java.util.List;

/** Factory Method: each subclass decides which concrete Question to create. */
public abstract class QuestionFactory {

    public abstract Question createQuestion(String text, String difficulty,
                                            String correctAnswer, List<String> incorrectAnswers);
}
