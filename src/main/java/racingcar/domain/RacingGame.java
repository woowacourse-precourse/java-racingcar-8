package racingcar.domain;

import racingcar.utils.RandomUtils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RacingGame {
    private final List<Car> cars;

    public RacingGame(List<String> carNames) {
        this.cars = createCars(carNames);
    }

    private List<Car> createCars(List<String> carNames) {
        List<Car> cars = new ArrayList<>();
        for (String carName : carNames) {
            cars.add(new Car(carName));
        }
        return cars;
    }

    public void raceOnce() {
        for (Car car : cars) {
            int randomNumber = RandomUtils.getRandomNumber();
            car.move(randomNumber);
        }
    }

    public List<Car> getCars() {
        return cars;
    }
}
