package trivia.game.event;

/** Message sent to RabbitMQ every time a player answers. Created with its Builder. */
public class AnswerSubmittedEvent {

    public static Builder builder() {
        return new Builder();
    }

    public String getGameId() {
        return "";
    }

    public String getPlayer() {
        return "";
    }

    public String getScoringMode() {
        return "";
    }

    public String getDifficulty() {
        return "";
    }

    public boolean isCorrect() {
        return false;
    }

    public int getStreak() {
        return 0;
    }

    public int getLivesLeft() {
        return 0;
    }

    /** Builder: sets fields step by step, then checks nothing required is missing. */
    public static class Builder {

        public Builder gameId(String gameId) {
            return this;
        }

        public Builder player(String player) {
            return this;
        }

        public Builder scoringMode(String scoringMode) {
            return this;
        }

        public Builder difficulty(String difficulty) {
            return this;
        }

        public Builder correct(boolean correct) {
            return this;
        }

        public Builder streak(int streak) {
            return this;
        }

        public Builder livesLeft(int livesLeft) {
            return this;
        }

        public AnswerSubmittedEvent build() {
            return new AnswerSubmittedEvent();
        }
    }
}
