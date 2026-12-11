package trivia.game.acceptance;

import org.junit.jupiter.api.Test;
import trivia.game.GameFacade;
import trivia.game.api.OpenTriviaAdapter;
import trivia.game.api.OpenTriviaQuestion;
import trivia.game.api.OpenTriviaResponse;
import trivia.game.event.AnswerSubmittedEvent;
import trivia.game.session.Game;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** A player plays a survival game through the Facade; every answer is published for scoring. */
class PlaySurvivalGameAcceptanceTest {

    private GameFacade facadeWith(List<AnswerSubmittedEvent> published) {
        // Open Trivia DB is faked, in its own URL-encoded format
        OpenTriviaQuestion sky = new OpenTriviaQuestion("boolean", "easy", "Sky%20is%20blue.", "True", List.of("False"));
        OpenTriviaQuestion math = new OpenTriviaQuestion("multiple", "medium", "2%2B2%3F", "4", List.of("3", "5", "6"));
        OpenTriviaResponse response = new OpenTriviaResponse(0, List.of(sky, math, sky, math, sky));
        return new GameFacade(new OpenTriviaAdapter(amount -> response), published::add);
    }

    @Test
    void playerBuildsAStreakAndEveryAnswerIsPublished() {
        List<AnswerSubmittedEvent> published = new ArrayList<>();
        GameFacade facade = facadeWith(published);

        // Given a started streak-mode game
        Game game = facade.createGame("Vivian", "streak");
        facade.startGame(game.getId());

        // Then the first question is decoded, with its choices
        assertEquals("Sky is blue.", facade.getCurrentQuestion(game.getId()).getText());
        assertEquals(List.of("True", "False"), facade.getCurrentQuestion(game.getId()).getChoices());

        // When they answer right, right, wrong
        facade.submitAnswer(game.getId(), "True");
        facade.submitAnswer(game.getId(), "4");
        facade.submitAnswer(game.getId(), "False");

        // Then the published answers carry the streak and lives
        assertEquals(List.of(1, 2, 0), published.stream().map(AnswerSubmittedEvent::getStreak).toList());
        assertEquals(List.of(3, 3, 2), published.stream().map(AnswerSubmittedEvent::getLivesLeft).toList());
        assertEquals("InProgress", facade.getGame(game.getId()).getStatus());
    }

    @Test
    void gameIsOverAfterThreeWrongAnswers() {
        List<AnswerSubmittedEvent> published = new ArrayList<>();
        GameFacade facade = facadeWith(published);
        Game game = facade.createGame("Vivian", "classic");
        facade.startGame(game.getId());

        // When the player gets 3 answers wrong
        facade.submitAnswer(game.getId(), "False");
        facade.submitAnswer(game.getId(), "3");
        facade.submitAnswer(game.getId(), "False");

        // Then it's Game Over with 0 lives, and no more answers are accepted
        assertEquals("GameOver", facade.getGame(game.getId()).getStatus());
        assertEquals(0, facade.getGame(game.getId()).getLives());
        assertThrows(IllegalStateException.class, () -> facade.submitAnswer(game.getId(), "4"));
        assertEquals(3, published.size());
    }
}
