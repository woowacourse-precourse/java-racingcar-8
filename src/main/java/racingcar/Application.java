package racingcar;

public class Application {
    public static void main(String[] args) {
        Game game = new Game(GameInput.getCarNames(), GameInput.getAttempts());
        game.play();
        GameOutput.printResult(game.getEntry(), game.getWinners(), game.getAttempts());
    }
}

