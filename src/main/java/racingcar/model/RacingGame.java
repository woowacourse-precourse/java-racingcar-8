package racingcar.model;

import java.util.List;

public class RacingGame {

    private final List<Car> carList;
    private final NumberGenerator generator;

    public RacingGame(List<Car> carList, NumberGenerator generator) {
        this.carList = carList;
        this.generator = generator;
    }

    public void playOneRound() {
        for (Car car : carList) {
            int number = generator.pick();
            car.move(number);
        }
    }

    public List<Car> getCars() {
        return carList;
    }
}
