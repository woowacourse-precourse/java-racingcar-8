package racingcar;

import java.util.List;

public class RacingGame {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void start() {
        List<String> carNames = inputView.getCarNames();
        Validator.validateCarNames(carNames);

        int tryCount = inputView.getTryCount();
        Validator.validateTryCount(tryCount);

        Cars cars = new Cars(carNames);

        outputView.printResultTitle();
        play(cars, tryCount);

        List<String> winners = cars.findWinners();
        outputView.printWinners(winners);
    }

    private void play(Cars cars, int tryCount) {
        for (int i = 0; i < tryCount; i++) {
            cars.moveAll();
            outputView.printRoundResult(cars);
        }
    }
}
