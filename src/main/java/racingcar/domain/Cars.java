package racingcar.domain;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Cars {
    private static final String DELIMITER = ",";

    private final List<Car> cars;

    public Cars(String carNames) {
        this.cars = createCars(carNames);
    }

    private List<Car> createCars(String carNames) {
        List<String> names = Arrays.stream(carNames.split(DELIMITER))
                .map(String::trim)
                .toList();

        validateDuplicateNames(names);

        return names.stream()
                .map(Car::new)
                .toList();
    }

    private void validateDuplicateNames(List<String> names) {
        long uniqueCount = names.stream()
                .distinct()
                .count();
        if (uniqueCount != names.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }

    public void moveAll(MoveStrategy moveStrategy) {
        for (Car car : cars) {
            car.move(moveStrategy);
        }
    }

    public List<Car> getWinners() {
        int maxPosition = findMaxPosition();
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .toList();
    }

    private int findMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }
}
