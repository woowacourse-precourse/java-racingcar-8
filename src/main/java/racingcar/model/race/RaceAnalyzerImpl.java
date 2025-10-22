package racingcar.model.race;

import java.util.List;
import racingcar.model.car.Car;
import racingcar.model.car.Cars;

public class RaceAnalyzerImpl implements RaceAnalyzer {
    @Override
    public List<String> getWinnerNames(Cars cars) {
        int longestDistance = getLongestDistance(cars);

        return cars.stream()
                .filter(car -> car.getForwardDistance() == longestDistance)
                .map(Car::getName)
                .toList();
    }

    private int getLongestDistance(Cars cars) {
        return cars.stream()
                .mapToInt(Car::getForwardDistance)
                .max()
                .orElseThrow();
    }
}
