package racingcar.model;

import java.util.ArrayList;
import java.util.List;

public class Cars {
    private static final String SEPARATOR = ",";

    private final List<Car> value;

    public Cars(final String carNames) {
        this.value = splitCarNames(carNames);
    }

    public Cars(final List<Car> cars) {
        this.value = cars;
    }

    private List<Car> splitCarNames(final String carNames) {
        final String[] cars = carNames.split(SEPARATOR);

        List<Car> result = new ArrayList<>();
        for(String carName : cars) {
            result.add(new Car(carName));
        }

        return result;
    }

    public void move() {
        value.forEach(Car::judgeMove);
    }

    public List<Car> getValue() {
        return value;
    }

    public List<Car> judgeWinners() {
        final int maxPosition = value.stream()
            .mapToInt(Car::getPosition)
            .max()
            .orElse(0);

        return value.stream()
            .filter(car -> car.getPosition() == maxPosition)
            .toList();
    }
}
