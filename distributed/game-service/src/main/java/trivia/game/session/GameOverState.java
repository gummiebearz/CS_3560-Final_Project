package trivia.game.session;

/** Reached when the player runs out of lives or questions. Nothing is allowed anymore. */
class GameOverState extends BaseGameState {

    @Override
    public String getName() {
        return "GameOver";
    }
}
