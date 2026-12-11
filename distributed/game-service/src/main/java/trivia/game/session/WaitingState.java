package trivia.game.session;

class WaitingState extends BaseGameState {

    @Override
    public String getName() {
        return "Waiting";
    }

    @Override
    public void start(Game game) {
        game.setState(new InProgressState());
    }
}
