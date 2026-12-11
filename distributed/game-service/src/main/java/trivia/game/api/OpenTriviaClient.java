package trivia.game.api;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/** The real HTTP call to Open Trivia DB (the public API). */
@Component
public class OpenTriviaClient implements OpenTriviaApi {
    private final RestClient restClient;

    public OpenTriviaClient(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("https://opentdb.com").build();
    }

    @Override
    public OpenTriviaResponse fetch(int amount) {
        return restClient.get()
                .uri("/api.php?amount={amount}&encode=url3986", amount)
                .retrieve()
                .body(OpenTriviaResponse.class);
    }
}
