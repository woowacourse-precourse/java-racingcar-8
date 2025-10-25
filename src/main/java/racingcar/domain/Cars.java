package racingcar.domain;

import java.util.List;

public class Cars {

    private final List<Car> cars;

    private Cars(List<Car> cars) {
        this.cars = cars;
    }

    public static Cars of(List<String> names) {
        return new Cars(names.stream()
                .map(Car::new)
                .toList());
    }

    public Integer carsSize() {
        return cars.size();
    }

    public void roundProcess() {
        cars.forEach(car -> car.goOrStop(RandomNumberFactory.createRandomNumber()));
    }

    public void printCurrent() {
        cars.forEach(Car::printNow);
    }
}
