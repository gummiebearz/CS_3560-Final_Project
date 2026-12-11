package trivia.game.session;

import trivia.game.question.Question;

import java.util.List;

/** State context: one player's survival game (3 lives) of trivia questions. */
public class Game {
    private final String id;
    private final String player;
    private final List<Question> questions;
    private int currentIndex = 0;
    private GameState state = new WaitingState();

    public Game(String id, String player, String scoringMode, List<Question> questions) {
        this.id = id;
        this.player = player;
        this.questions = List.copyOf(questions);
    }

    public String getId() {
        return id;
    }

    public String getPlayer() {
        return player;
    }

    public String getScoringMode() {
        return "";
    }

    public int getLives() {
        return 0;
    }

    public int getStreak() {
        return 0;
    }

    public String getStatus() {
        return state.getName();
    }

    public void start() {
        state.start(this);
    }

    public Question getCurrentQuestion() {
        return state.getCurrentQuestion(this);
    }

    public boolean submitAnswer(String answer) {
        return state.submitAnswer(this, answer);
    }

    void setState(GameState state) {
        this.state = state;
    }

    Question questionAtCurrentIndex() {
        return questions.get(currentIndex);
    }

    void moveToNextQuestion() {
        currentIndex++;
    }

    boolean hasCurrentQuestion() {
        return currentIndex < questions.size();
    }

    void recordCorrectAnswer() {
    }

    void recordWrongAnswer() {
    }

    boolean hasLivesLeft() {
        return true;
    }
}
