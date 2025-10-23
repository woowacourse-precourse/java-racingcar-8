package racingcar.dto;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import racingcar.exception.ErrorMessage;
import racingcar.model.Car;

public class Cars implements Iterable<Car> {

    private final static int MIN_CAR_NUMBER = 1;
    private final static int MAX_CAR_NUMBER = 50;

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        validateCarNumber(cars);
        validateDuplicate(cars);
        this.cars = List.copyOf(cars);
    }

    public List<Car> getCars() {
        return cars;
    }

    private void validateCarNumber(List<Car> cars) {
        if (cars.size() <= MIN_CAR_NUMBER || cars.size() > MAX_CAR_NUMBER) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_CAR_NUMBER.getMessage());
        }

    }

    private void validateDuplicate(List<Car> cars) {
        long uniqueNameCount = cars.stream()
                                    .map(Car::getName)
                                    .distinct().count();

        if (uniqueNameCount != cars.size()) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_CAR_NAME.getMessage());
        }
    }

    public Winners findWinners() {
        int maxPosition = findMaxPosition();

        List<String> winners = cars.stream()
                                   .filter(car -> car.getPosition() == maxPosition)
                                   .map(Car::getName)
                                   .toList();

        return new Winners(winners);
    }

    private int findMaxPosition() {
        return cars.stream()
                   .mapToInt(Car::getPosition)
                   .max()
                   .orElse(0);
    }

    @Override
    public Iterator<Car> iterator() {
        return cars.iterator();
    }
}
