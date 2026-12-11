package trivia.game.event;

/** Observer subject side: announces answers to whoever is subscribed (via RabbitMQ). */
public interface AnswerPublisher {
    void publish(AnswerSubmittedEvent event);
}
