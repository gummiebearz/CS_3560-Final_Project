package trivia.scoring.event;

/** The answer message as received from RabbitMQ (scoring-service's own copy of the format). */
public record AnswerSubmittedEvent(String gameId, String player, String scoringMode, String difficulty,
                                   boolean correct, int streak, int livesLeft) {
}
