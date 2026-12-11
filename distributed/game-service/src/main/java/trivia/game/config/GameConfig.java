package trivia.game.config;

import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import trivia.game.GameFacade;
import trivia.game.api.OpenTriviaAdapter;
import trivia.game.api.OpenTriviaApi;
import trivia.game.event.AnswerPublisher;
import trivia.game.question.QuestionSource;

/** Wires the plain-Java classes together and sets up RabbitMQ. */
@Configuration
public class GameConfig {
    public static final String ANSWERS_EXCHANGE = "trivia.answers";

    @Bean
    public FanoutExchange answersExchange() {
        return new FanoutExchange(ANSWERS_EXCHANGE);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public QuestionSource questionSource(OpenTriviaApi openTriviaApi) {
        return new OpenTriviaAdapter(openTriviaApi);
    }

    @Bean
    public GameFacade gameFacade(QuestionSource questionSource, AnswerPublisher answerPublisher) {
        return new GameFacade(questionSource, answerPublisher);
    }
}
