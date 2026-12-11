package trivia.game.api;

import trivia.game.question.Question;
import trivia.game.question.QuestionSource;

import java.util.List;

/** Adapter: turns Open Trivia DB responses into our Question objects. */
public class OpenTriviaAdapter implements QuestionSource {

    public OpenTriviaAdapter(OpenTriviaApi api) {
    }

    @Override
    public List<Question> fetchQuestions(int amount) {
        return List.of();
    }
}
