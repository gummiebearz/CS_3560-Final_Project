package trivia.game.api;

import trivia.game.question.MultipleChoiceQuestionFactory;
import trivia.game.question.Question;
import trivia.game.question.QuestionFactory;
import trivia.game.question.QuestionSource;
import trivia.game.question.TrueFalseQuestionFactory;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Adapter: turns Open Trivia DB responses into our Question objects. */
public class OpenTriviaAdapter implements QuestionSource {
    private final OpenTriviaApi api;
    private final Map<String, QuestionFactory> factories = Map.of(
            "multiple", new MultipleChoiceQuestionFactory(),
            "boolean", new TrueFalseQuestionFactory());

    public OpenTriviaAdapter(OpenTriviaApi api) {
        this.api = api;
    }

    @Override
    public List<Question> fetchQuestions(int amount) {
        OpenTriviaResponse response = api.fetch(amount);
        if (response.response_code() != 0) {
            throw new IllegalStateException("Open Trivia DB returned response code " + response.response_code());
        }
        List<Question> questions = new ArrayList<>();
        for (OpenTriviaQuestion raw : response.results()) {
            questions.add(convert(raw));
        }
        return questions;
    }

    private Question convert(OpenTriviaQuestion raw) {
        String type = decode(raw.type());
        QuestionFactory factory = factories.get(type);
        if (factory == null) {
            throw new IllegalArgumentException("Unknown question type: " + type);
        }
        List<String> incorrect = new ArrayList<>();
        for (String answer : raw.incorrect_answers()) {
            incorrect.add(decode(answer));
        }
        return factory.createQuestion(decode(raw.question()), decode(raw.difficulty()),
                decode(raw.correct_answer()), incorrect);
    }

    private String decode(String text) {
        return URLDecoder.decode(text, StandardCharsets.UTF_8);
    }
}
