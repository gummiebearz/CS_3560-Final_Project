package trivia.game.question;

import java.util.List;

/** Adapter target: what the game needs, in our own format. */
public interface QuestionSource {
    List<Question> fetchQuestions(int amount);
}
