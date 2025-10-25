package racingcar.domain.round;

import racingcar.domain.car.Car;

import java.util.List;

public class Round {

    private final List<Car> carGroup;

    private Round(List<Car> carGroup) {
        this.carGroup = carGroup;
    }

    public static Round from(List<Car> carGroup) {
        return new Round(carGroup);
    }

    public void start() {
        for(Car car : carGroup) {
            car.tryToMove();
        }
    }

}
