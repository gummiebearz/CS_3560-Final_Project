package trivia.game.api;

import java.util.List;

/** One question exactly as Open Trivia DB sends it (snake_case JSON names). */
public record OpenTriviaQuestion(String type, String difficulty, String question,
                                 String correct_answer, List<String> incorrect_answers) {
}
