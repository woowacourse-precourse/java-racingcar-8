package racingcar;

public class Application {
    public static void main(String[] args) {
        final InputView inputView = new InputView();
        final OutputView outputView = new OutputView();

        final RacingGameController racingGameController = new RacingGameController(inputView, outputView);
        racingGameController.run();
    }
}
