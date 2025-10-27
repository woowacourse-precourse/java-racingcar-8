package racingcar.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Cars {

    private static final String DUPLICATE_CAR_ERROR_MESSAGE = "자동차 이름은 중복될 수 없습니다.";

    private final List<Car> cars;

    public Cars(List<String> names) {
        List<Car> cars = generateCars(names);
        validateDuplicateCar(cars);
        this.cars = cars;
    }

    public List<String> getNames() {
        return cars.stream()
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    public List<Integer> getPositions() {
        return cars.stream()
                .map(Car::getPosition)
                .collect(Collectors.toList());
    }

    private List<Car> generateCars(List<String> names) {
        return names.stream()
                .map(Car::new)
                .toList();
    }

    private void validateDuplicateCar(List<Car> cars) {
        if (isDuplicate(cars)) {
            throw new IllegalArgumentException(DUPLICATE_CAR_ERROR_MESSAGE);
        }
    }

    private boolean isDuplicate(List<Car> cars) {
        Set<Car> uniqueCars = new HashSet<>(cars);
        return cars.size() != uniqueCars.size();
    }
}
