package trivia.scoring.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import trivia.scoring.config.ScoringConfig;
import trivia.scoring.event.AnswerSubmittedEvent;

/** Observer: subscribed to the answers queue; hands each message to the Template Method handler. */
@Component
public class AnswerListener {
    private final AnswerScoringHandler handler;

    public AnswerListener(AnswerScoringHandler handler) {
        this.handler = handler;
    }

    @RabbitListener(queues = ScoringConfig.SCORING_QUEUE)
    public void onAnswer(AnswerSubmittedEvent answer) {
        handler.handle(answer);
    }
}
