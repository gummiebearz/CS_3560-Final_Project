package trivia.game.api;

/** Adaptee: the external API in its own format (URL-encoded strings, snake_case fields). */
public interface OpenTriviaApi {
    OpenTriviaResponse fetch(int amount);
}
