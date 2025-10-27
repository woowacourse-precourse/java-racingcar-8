package racingcar.domain.race.judge;

import java.util.List;
import java.util.stream.Collectors;

import racingcar.domain.car.Car;
import racingcar.domain.car.Position;

public class DistanceBasedWinnerJudge implements WinnerJudge {
    @Override
    public List<Car> findWinners(List<Car> cars) {
        Position maxPosition = findMaxPosition(cars);

        return cars.stream()
                .filter(car -> car.position().equals(maxPosition))
                .collect(Collectors.toList());
    }

    public static Position findMaxPosition(List<Car> cars) {
        return cars.stream()
                .map(Car::position)
                .max(Position::compareTo)
                .orElse(Position.init());
    }

}
