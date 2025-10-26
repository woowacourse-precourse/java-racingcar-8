package racingcar.domain;

import racingcar.util.RaceUtil;

import java.util.Comparator;
import java.util.List;

import static racingcar.vaild.Validation.*;

public class RaceCars {
    private final List<RaceCar> cars;

    public RaceCars(List<RaceCar> cars) {
        this.cars = cars;
    }

    public void moveAll() {
        for (RaceCar car : cars) {
            car.move(RaceUtil.randomDice());
        }
    }

    public List<RaceCar> findWinners() {
        int maxPosition = findMaxPosition();

        if (maxPosition == 0) {
            return List.of();
        }

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .toList();
    }

    private Integer findMaxPosition() {
        return cars.stream()
                .map(RaceCar::getPosition)
                .max(Comparator.naturalOrder())
                .orElse(0);
    }

    public List<RaceCar> getCars() {
        return List.copyOf(cars);
    }
}
