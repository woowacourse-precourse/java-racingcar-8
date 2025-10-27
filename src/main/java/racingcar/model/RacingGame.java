package racingcar.model;

import java.util.List;

public class RacingGame {

    private final List<Car> carList;

    public RacingGame(List<Car> carList) {
        this.carList = carList;
    }

    public List<Car> getCars() {
        return carList;
    }
}
