package trivia.game.api;

import java.util.List;

/** Open Trivia DB response body, as-is. */
public record OpenTriviaResponse(int response_code, List<OpenTriviaQuestion> results) {
}
