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

    public void runRounds(final Cars cars, final int attemptCount, final OutputView outputView) {
        outputView.printExecutionHeader();
        for (int i = 0; i < attemptCount; i++) {
            cars.advanceAll(rng);
            outputView.printRound(cars);
        }
        outputView.printWinners(cars.findWinners());
    }
}
