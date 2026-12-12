package trivia.game;

import trivia.game.event.AnswerPublisher;
import trivia.game.event.AnswerSubmittedEvent;
import trivia.game.question.Question;
import trivia.game.question.QuestionSource;
import trivia.game.session.Game;

import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/** Facade: the single entry point the REST controller uses. */
public class GameFacade {
    private static final int QUESTIONS_PER_GAME = 10;
    private static final Set<String> SCORING_MODES = Set.of("classic", "streak");

    private final QuestionSource questionSource;
    private final AnswerPublisher publisher;
    private final Map<String, Game> games = new ConcurrentHashMap<>();

    public GameFacade(QuestionSource questionSource, AnswerPublisher publisher) {
        this.questionSource = questionSource;
        this.publisher = publisher;
    }

    public Game createGame(String player, String scoringMode) {
        if (!SCORING_MODES.contains(scoringMode)) {
            throw new IllegalArgumentException("Scoring mode must be classic or streak");
        }
        Game game = new Game(UUID.randomUUID().toString(), player, scoringMode,
                questionSource.fetchQuestions(QUESTIONS_PER_GAME));
        games.put(game.getId(), game);
        return game;
    }

    public Game startGame(String gameId) {
        Game game = getGame(gameId);
        game.start();
        return game;
    }

    public Question getCurrentQuestion(String gameId) {
        return getGame(gameId).getCurrentQuestion();
    }

    public boolean submitAnswer(String gameId, String answer) {
        Game game = getGame(gameId);
        Question question = game.getCurrentQuestion();
        boolean correct = game.submitAnswer(answer);
        publisher.publish(toAnswerEvent(game, question, correct));
        return correct;
    }

    public Game getGame(String gameId) {
        Game game = games.get(gameId);
        if (game == null) {
            throw new NoSuchElementException("No game with id " + gameId);
        }
        return game;
    }

    private AnswerSubmittedEvent toAnswerEvent(Game game, Question question, boolean correct) {
        return AnswerSubmittedEvent.builder()
                .gameId(game.getId())
                .player(game.getPlayer())
                .scoringMode(game.getScoringMode())
                .difficulty(question.getDifficulty())
                .correct(correct)
                .streak(game.getStreak())
                .livesLeft(game.getLives())
                .build();
    }
}
