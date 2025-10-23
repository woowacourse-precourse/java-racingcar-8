package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import racingcar.domain.strategy.RandomMoveStrategy;

public class RacingCarManager {
    private static final int MIN_CAR_COUNT = 1;
    private static final int MAX_CAR_COUNT = 100;
    private final List<RacingCar> racingCars;

    private RacingCarManager(List<RacingCar> racingCars) {
        validateIsDuplicated(racingCars);
        validateSize(racingCars);
        this.racingCars = racingCars;
    }

    public static RacingCarManager from(List<String> names) {
        return new RacingCarManager(names.stream()
                .map(name -> RacingCar.from(name, new RandomMoveStrategy()))
                .toList());
    }

    public static RacingCarManager of(List<RacingCar> racingCars) {
        return new RacingCarManager(Collections.unmodifiableList(new ArrayList<>(racingCars)));
    }

    public void moveCars() {
        racingCars.forEach(RacingCar::move);
    }

    public List<RacingCarSnapshot> getCarSnapshots() {
        return racingCars.stream()
                .map(RacingCarSnapshot::from)
                .toList();
    }

    public List<RacingCar> findWinner() {
        int max = getMaxDistance();
        return racingCars.stream()
                .filter(car -> car.showMoveDistance() == max)
                .toList();
    }

    private int getMaxDistance() {
        return racingCars.stream()
                .mapToInt(RacingCar::showMoveDistance)
                .max()
                .orElse(0);
    }

    private void validateSize(List<RacingCar> racingCars) {
        int size = racingCars.size();
        if (size < MIN_CAR_COUNT || size > MAX_CAR_COUNT) {
            throw new IllegalArgumentException("자동차 개수는 1대 이상, 100대 이하여야 합니다.");
        }
    }

    private void validateIsDuplicated(List<RacingCar> racingCars) {
        long distinctSize = racingCars.stream()
                .map(RacingCar::showCarName)
                .distinct()
                .count();
        if (distinctSize != racingCars.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }
}
