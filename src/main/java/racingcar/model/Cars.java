package racingcar.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Cars {

    private static final String INVALID_SIZE = "자동차가 한 대 이상 필요합니다";

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        validateSize(cars);
        this.cars = Collections.unmodifiableList(cars);
    }

    public void moveAll(RandomNumber randomNumber) {
        for (Car car : cars) {
            car.move(randomNumber);
        }
    }

    public List<String> findWinner() {
        if (cars.isEmpty()) {
            return Collections.emptyList();
        }

        return cars.stream()
                .filter(car -> car.getPosition() == getMaxPosition())
                .map(Car::getName)
                .toList();
    }

    public List<Car> toList() {
        return cars;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Cars cars1)) {
            return false;
        }
        return Objects.equals(cars, cars1.cars);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cars);
    }

    private int getMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    private static void validateSize(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException(INVALID_SIZE);
        }
    }

}
