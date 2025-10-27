package racingcar.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import racingcar.model.rule.MoveRule;

public class Cars {

    private static final String DUPLICATE_CAR_ERROR_MESSAGE = "자동차 이름은 중복될 수 없습니다.";

    private final List<Car> cars;

    private Cars(List<Car> cars) {
        validateDuplicateCar(cars);
        this.cars = cars;
    }

    public static Cars fromNames(List<String> names) {
        return new Cars(
                names.stream()
                        .map(Car::new)
                        .toList()
        );
    }

    public static Cars fromCars(List<Car> cars) {
        return new Cars(
                cars.stream()
                        .map(car -> new Car(car.getName(), car.getPosition()))
                        .toList()
        );
    }

    public void moveAll(MoveRule moveRule) {
        cars.forEach(car -> car.tryMove(moveRule));
    }

    public List<Car> getCars() {
        return cars;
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
