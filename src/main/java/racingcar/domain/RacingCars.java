package racingcar.domain;

import racingcar.exception.UserInputException;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static racingcar.exception.ErrorCode.EMPTY_RACING_CARS;
import static racingcar.exception.ErrorCode.RACING_CAR_DUPLICATE;

public class RacingCars {

    private final List<Car> racingCars;

    public RacingCars(List<Car> racingCars) {
        validateDuplicatedCar(racingCars);
        this.racingCars = racingCars;
    }

    private void validateDuplicatedCar(List<Car> racingCars) {
        Set<Car> racingCarSet = new HashSet<>(racingCars);
        if (racingCarSet.size() != racingCars.size()) {
            throw new UserInputException(RACING_CAR_DUPLICATE);
        }
    }

    public List<Car> determineWinners() {
        final Car maxMileageCar = findMaxMileageCar();
        return findSameMileageCar(maxMileageCar);
    }

    private Car findMaxMileageCar() {
        return racingCars.stream()
                .max(Car::compareTo)
                .orElseThrow(() -> new UserInputException(EMPTY_RACING_CARS));
    }

    private List<Car> findSameMileageCar(Car maxMileageCar) {
        return racingCars.stream()
                .filter(maxMileageCar::hasSameMileage)
                .toList();
    }

    public List<Car> getRacingCars() {
        return Collections.unmodifiableList(racingCars);
    }

}
