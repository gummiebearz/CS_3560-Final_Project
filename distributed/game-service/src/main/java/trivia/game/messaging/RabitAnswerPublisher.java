package trivia.game.messaging;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import trivia.game.config.GameConfig;
import trivia.game.event.AnswerPublisher;
import trivia.game.event.AnswerSubmittedEvent;

/** Publishes each answer to the RabbitMQ fanout exchange; every subscribed queue gets a copy. */
@Component
public class RabbitAnswerPublisher implements AnswerPublisher {
    private final RabbitTemplate rabbitTemplate;

    public RabbitAnswerPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void publish(AnswerSubmittedEvent event) {
        rabbitTemplate.convertAndSend(GameConfig.ANSWERS_EXCHANGE, "", event);
    }
}
