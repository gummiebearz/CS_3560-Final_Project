package trivia.game.event;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnswerSubmittedEventTest {

    @Test
    void builderSetsEveryField() {
        AnswerSubmittedEvent event = AnswerSubmittedEvent.builder()
                .gameId("g1")
                .player("Vivian")
                .scoringMode("streak")
                .difficulty("hard")
                .correct(true)
                .streak(4)
                .livesLeft(2)
                .build();

        assertEquals("g1", event.getGameId());
        assertEquals("Vivian", event.getPlayer());
        assertEquals("streak", event.getScoringMode());
        assertEquals("hard", event.getDifficulty());
        assertTrue(event.isCorrect());
        assertEquals(4, event.getStreak());
        assertEquals(2, event.getLivesLeft());
    }

    @Test
    void buildThrowsWhenRequiredFieldIsMissing() {
        AnswerSubmittedEvent.Builder builder = AnswerSubmittedEvent.builder()
                .gameId("g1").player("Vivian").difficulty("easy");

        assertThrows(IllegalStateException.class, builder::build);
    }
}
