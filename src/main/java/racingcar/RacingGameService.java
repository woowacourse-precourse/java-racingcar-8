package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingGameService {
    private final RandomNumberGenerator rng;

    public RacingGameService(final RandomNumberGenerator rng) {
        this.rng = rng;
    }

    public Cars prepareCars(final List<String> names) {
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(new Car(name));
        }
        return new Cars(cars);
    }

    public void play(final int attemptCount, final Cars cars, final OutputView outputView) {
        outputView.printExecutionHeader();
        runAllRounds(attemptCount, cars, outputView);
        printFinalWinners(cars, outputView);
    }

    private void runAllRounds(final int attemptCount, final Cars cars, final OutputView outputView) {
        for (int i = 0; i < attemptCount; i++) {
            executeSingleRound(cars, outputView);
        }
    }

    private void executeSingleRound(final Cars cars, final OutputView outputView) {
        cars.advanceAll(rng);
        outputView.printRound(cars);
    }

    private void printFinalWinners(final Cars cars, final OutputView outputView) {
        outputView.printWinners(cars.findWinners());
    }
}
