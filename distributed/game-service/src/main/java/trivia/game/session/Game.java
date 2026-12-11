package trivia.game.session;

import trivia.game.question.Question;

import java.util.List;

/** State context: one player's survival game (3 lives) of trivia questions. */
public class Game {
    private static final int STARTING_LIVES = 3;

    private final String id;
    private final String player;
    private final String scoringMode;
    private final List<Question> questions;
    private int currentIndex = 0;
    private int lives = STARTING_LIVES;
    private int streak = 0;
    private GameState state = new WaitingState();

    public Game(String id, String player, String scoringMode, List<Question> questions) {
        this.id = id;
        this.player = player;
        this.scoringMode = scoringMode;
        this.questions = List.copyOf(questions);
    }

    public String getId() {
        return id;
    }

    public String getPlayer() {
        return player;
    }

    public String getScoringMode() {
        return scoringMode;
    }

    public int getLives() {
        return lives;
    }

    public int getStreak() {
        return streak;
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
        streak++;
    }

    void recordWrongAnswer() {
        streak = 0;
        lives--;
    }

    boolean hasLivesLeft() {
        return lives > 0;
    }
}
