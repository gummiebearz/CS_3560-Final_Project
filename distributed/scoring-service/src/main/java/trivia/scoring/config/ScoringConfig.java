package trivia.scoring.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import trivia.scoring.board.Scoreboard;
import trivia.scoring.messaging.AnswerScoringHandler;

/** Subscribes scoring-service to game-service's answers and wires the plain-Java classes. */
@Configuration
public class ScoringConfig {
    public static final String ANSWERS_EXCHANGE = "trivia.answers";
    public static final String SCORING_QUEUE = "scoring.answers";

    @Bean
    public FanoutExchange answersExchange() {
        return new FanoutExchange(ANSWERS_EXCHANGE);
    }

    @Bean
    public Queue scoringQueue() {
        return new Queue(SCORING_QUEUE);
    }

    @Bean
    public Binding scoringBinding(Queue scoringQueue, FanoutExchange answersExchange) {
        return BindingBuilder.bind(scoringQueue).to(answersExchange);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        Jackson2JsonMessageConverter converter = new Jackson2JsonMessageConverter();
        converter.setAlwaysConvertToInferredType(true);
        return converter;
    }

    @Bean
    public Scoreboard scoreboard() {
        return new Scoreboard();
    }

    @Bean
    public AnswerScoringHandler answerScoringHandler(Scoreboard scoreboard) {
        return new AnswerScoringHandler(scoreboard);
    }
}
