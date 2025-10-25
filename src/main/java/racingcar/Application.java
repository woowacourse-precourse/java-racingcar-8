package racingcar;

public class Application {
    public static void main(String[] args) {
        InputView input = new InputView();
        OutputView output = new OutputView();

        String rawNames = input.readCarNames();
        int tryCount = input.readTryCount();

        RacingGame game = RacingGame.of(rawNames, tryCount);
        output.printTitle();

        game.playEachRound(positions -> output.printRound(positions));
        output.printWinners(game.findWinners());
    }
}
