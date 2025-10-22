package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class RacingCarGame {
    private List<Car> cars;
    private int attemptCount;

    public RacingCarGame(List<String> carNames, int attemptCount) {
        prepareCars(carNames);
        this.attemptCount = attemptCount;
    }

    private void prepareCars(List<String> carNames) {
        cars = new ArrayList<>();
        for (String name : carNames) {
            cars.add(new Car(name));
        }
    }
}
