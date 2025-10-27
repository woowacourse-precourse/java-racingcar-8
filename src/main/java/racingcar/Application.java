package racingcar;

public class Application {
    public static void main(String[] args) {
        String[] carNames = InputView.getCarNames();
        int tryCount = InputView.getTryCount();

        RacingGame game = new RacingGame(carNames, tryCount);
        game.run();
    }
}
