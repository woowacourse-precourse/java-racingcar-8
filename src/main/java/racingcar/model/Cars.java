package racingcar.model;

import racingcar.dto.Winners;
import racingcar.exception.ApplicationException;
import racingcar.exception.CarException;
import racingcar.model.strategy.NumberGenerator;

import java.util.*;

public class Cars {

    private final List<Car> cars;
    private final NumberGenerator numberGenerator;

    public Cars(List<Car> cars, NumberGenerator numberGenerator) {
        this.cars = cars;
        this.numberGenerator = numberGenerator;
    }

    public static Cars of(List<String> carNames, NumberGenerator numberGenerator) {
        validateDuplicateCar(carNames);
        List<Car> cars = new ArrayList<>();
        for (String carName : carNames) {
            cars.add(Car.from(carName));
        }
        return new Cars(cars, numberGenerator);
    }

    private static void validateDuplicateCar(List<String> carNames) {
        Set<String> uniqueNames = new HashSet<>(carNames);
        if (uniqueNames.size() != carNames.size()) {
            throw new ApplicationException(CarException.DUPLICATE_NAME);
        }
    }

    public void runRound() {
        for (Car car : cars) {
            car.tryMove(numberGenerator.generate());
        }
    }

    public Winners getWinners() {
        int winningPosition = findLeadingPosition();
        return new Winners(
                cars.stream()
                        .filter(car -> car.isSamePosition(winningPosition))
                        .map(Car::getName)
                        .toList()
        );
    }

    private int findLeadingPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }
}
