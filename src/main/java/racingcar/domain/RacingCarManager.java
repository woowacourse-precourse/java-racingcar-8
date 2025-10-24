package racingcar.domain;

import static racingcar.constants.ExceptionMessage.CAR_NAME_CANNOT_BE_DUPLICATE;
import static racingcar.constants.ExceptionMessage.INVALID_CAR_RANGE;

import java.util.List;
import racingcar.domain.strategy.MoveStrategy;

public class RacingCarManager {
    private static final int MIN_CAR_COUNT = 1;
    private static final int MAX_CAR_COUNT = 100;
    private final List<RacingCar> racingCars;

    private RacingCarManager(List<RacingCar> racingCars) {
        validateIsDuplicated(racingCars);
        validateSize(racingCars);
        this.racingCars = racingCars.stream()
                .map(car -> RacingCar.from(
                        car.showCarName().toString(),
                        car.showMoveDistance()))
                .toList();
    }

    public static RacingCarManager from(List<RacingCar> racingCars) {
        return new RacingCarManager(racingCars);
    }

    public void moveCars(MoveStrategy strategy) {
        racingCars.forEach(car -> car.move(strategy));
    }

    public List<RacingCarSnapshot> getCarSnapshots() {
        return racingCars.stream()
                .map(RacingCarSnapshot::from)
                .toList();
    }

    public List<RacingCarSnapshot> findWinner() {
        int max = getMaxDistance();
        return racingCars.stream()
                .filter(car -> car.showMoveDistance() == max)
                .map(RacingCarSnapshot::from)
                .toList();
    }

    private void validateIsDuplicated(List<RacingCar> racingCars) {
        long distinctSize = racingCars.stream()
                .map(RacingCar::showCarName)
                .distinct()
                .count();
        if (distinctSize != racingCars.size()) {
            throw new IllegalArgumentException(CAR_NAME_CANNOT_BE_DUPLICATE.getMessage());
        }
    }

    private void validateSize(List<RacingCar> racingCars) {
        int size = racingCars.size();
        if (size < MIN_CAR_COUNT || size > MAX_CAR_COUNT) {
            throw new IllegalArgumentException(INVALID_CAR_RANGE.getMessage(MIN_CAR_COUNT, MAX_CAR_COUNT));
        }
    }

    private int getMaxDistance() {
        return racingCars.stream()
                .mapToInt(RacingCar::showMoveDistance)
                .max()
                .orElse(0);
    }


}
