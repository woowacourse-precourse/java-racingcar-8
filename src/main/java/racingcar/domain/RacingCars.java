package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.strategy.MoveStrategy;

public class RacingCars {

    /**
     * 경주에 참여하는 모든 자동차들
     */
    private final List<Car> cars;

    public RacingCars(List<String> names, MoveStrategy moveStrategy) {
        validateNames(names);
        this.cars = names.stream()
                .map(name -> new Car(name, moveStrategy))
                .toList();
    }

    private void validateNames(List<String> names) {
        if (names.size() < 2) {
            throw new IllegalArgumentException("최소 2대 이상의 자동차를 입력해야 합니다.");
        }
        if (names.stream().distinct().count() != names.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }

    public void moveAll() {
        cars.forEach(Car::move);
    }

    public List<String> findWinners() {
        Car farthest = findFarthestCar();
        return cars.stream()
                .filter(car -> car.isSamePositionAs(farthest))
                .map(Car::getName)
                .toList();
    }

    private Car findFarthestCar() {
        return cars.stream()
                .reduce(Car::fartherCar)
                .orElseThrow();
    }

    @Override
    public String toString() {
        return cars.stream()
                .map(Car::toString)
                .collect(Collectors.joining("\n"));
    }
}
