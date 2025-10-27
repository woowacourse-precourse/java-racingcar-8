package racingcar;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        List<String> carNames = inputView.readCarNames();
        int racingCount = inputView.readRacingCount();

        Cars cars = new Cars(carNames, new RandomMoveStrategy());
        OutputView outputView = new OutputView();
        runRacing(cars, racingCount, outputView);
        printWinners(cars, outputView);
    }

    private static void runRacing(Cars cars, int racingCount, OutputView outputView) {
        outputView.printRacingStart();
        for (int round = 0; round < racingCount; round++) {
            cars.moveAll();
            outputView.printRoundResult(cars.getCars());
        }
    }

    private static void printWinners(Cars cars, OutputView outputView) {
        List<String> winners = cars.findWinners();
        outputView.printWinners(winners);
    }
}
