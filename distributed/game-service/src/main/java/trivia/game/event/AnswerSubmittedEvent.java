package trivia.game.event;

/** Message sent to RabbitMQ every time a player answers. Created with its Builder. */
public class AnswerSubmittedEvent {
    private final String gameId;
    private final String player;
    private final String scoringMode;
    private final String difficulty;
    private final boolean correct;
    private final int streak;
    private final int livesLeft;

    private AnswerSubmittedEvent(Builder builder) {
        this.gameId = builder.gameId;
        this.player = builder.player;
        this.scoringMode = builder.scoringMode;
        this.difficulty = builder.difficulty;
        this.correct = builder.correct;
        this.streak = builder.streak;
        this.livesLeft = builder.livesLeft;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getGameId() {
        return gameId;
    }

    public String getPlayer() {
        return player;
    }

    public String getScoringMode() {
        return scoringMode;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public boolean isCorrect() {
        return correct;
    }

    public int getStreak() {
        return streak;
    }

    public int getLivesLeft() {
        return livesLeft;
    }

    /** Builder: sets fields step by step, then checks nothing required is missing. */
    public static class Builder {
        private String gameId;
        private String player;
        private String scoringMode;
        private String difficulty;
        private boolean correct;
        private int streak;
        private int livesLeft;

        public Builder gameId(String gameId) {
            this.gameId = gameId;
            return this;
        }

        public Builder player(String player) {
            this.player = player;
            return this;
        }

        public Builder scoringMode(String scoringMode) {
            this.scoringMode = scoringMode;
            return this;
        }

        public Builder difficulty(String difficulty) {
            this.difficulty = difficulty;
            return this;
        }

        public Builder correct(boolean correct) {
            this.correct = correct;
            return this;
        }

        public Builder streak(int streak) {
            this.streak = streak;
            return this;
        }

        public Builder livesLeft(int livesLeft) {
            this.livesLeft = livesLeft;
            return this;
        }

        public AnswerSubmittedEvent build() {
            if (gameId == null || player == null || scoringMode == null || difficulty == null) {
                throw new IllegalStateException("gameId, player, scoringMode and difficulty are required");
            }
            return new AnswerSubmittedEvent(this);
        }
    }
}
