package racingcar.domain;

import racingcar.global.exception.UserInputException;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static racingcar.global.exception.ErrorCode.*;

public class RacingCars {

    private final List<Car> racingCars;
    private static final int RACING_CAR_MIN_COUNT = 2;

    public RacingCars(List<Car> racingCars) {
        validateCarCount(racingCars);
        validateDuplicatedCar(racingCars);
        this.racingCars = racingCars;
    }

    private void validateCarCount(List<Car> racingCars) {
        if (racingCars.size() < RACING_CAR_MIN_COUNT) {
            throw new UserInputException(RACING_CAR_SHORTAGE);
        }
    }

    private void validateDuplicatedCar(List<Car> racingCars) {
        Set<Car> racingCarSet = new HashSet<>(racingCars);
        if (racingCarSet.size() != racingCars.size()) {
            throw new UserInputException(RACING_CAR_DUPLICATE);
        }
    }

    public Car findMaxMileageCar() {
        return racingCars.stream()
                .max(Car::compareTo)
                .orElseThrow(() -> new UserInputException(EMPTY_RACING_CARS));
    }

    public List<Car> findSameMileageCar(Car targetCar) {
        return racingCars.stream()
                .filter(targetCar::hasSameMileage)
                .toList();
    }

    public List<Car> getRacingCars() {
        return Collections.unmodifiableList(racingCars);
    }

}
