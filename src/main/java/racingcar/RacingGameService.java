package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingGameService {
    private final RandomNumberGenerator rng;

    public RacingGameService(final RandomNumberGenerator rng) {
        this.rng = rng;
    }

    public RacingCars prepareCars(final List<String> names) {
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(new Car(name));
        }
        return new RacingCars(cars);
    }

    public void play(final int attemptCount, final RacingCars racingCars, final OutputView outputView) {
        outputView.printExecutionHeader();
        runAllRounds(attemptCount, racingCars, outputView);
        printFinalWinners(racingCars, outputView);
    }

    private void runAllRounds(final int attemptCount, final RacingCars racingCars, final OutputView outputView) {
        for (int i = 0; i < attemptCount; i++) {
            executeSingleRound(racingCars, outputView);
        }
    }

    private void executeSingleRound(final RacingCars racingCars, final OutputView outputView) {
        racingCars.advanceAll(rng);
        outputView.printRound(racingCars);
    }

    private void printFinalWinners(final RacingCars racingCars, final OutputView outputView) {
        outputView.printWinners(racingCars.findWinners());
    }
}
