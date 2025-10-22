package racingcar.model;

import java.util.List;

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
                .orElseThrow(() -> new IllegalArgumentException("최대 값을 찾을 수 없습니다."));
    }
}
