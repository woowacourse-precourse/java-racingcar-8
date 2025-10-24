package racingcar.domain;

import racingcar.exception.UserInputException;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    public List<Car> rank() {
        return racingCars.stream()
                .sorted(Comparator.comparing(Car::getMileage).reversed()).toList();
    }
}
