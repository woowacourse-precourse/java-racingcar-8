package racingcar;

public class Application {
    public static void main(String[] args) {
        //TODO: 실제 게임과 출력 구현
        Game game = new Game(GameInput.getCarNames(), GameInput.getAttempts());
        game.play();
        GameOutput.printResult(game.getEntry(),game.getHistory(), game.getWinners());
    }
}

