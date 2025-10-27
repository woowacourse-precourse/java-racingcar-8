package racingcar.model;

import java.util.List;
import racingcar.model.strategy.MovingRule;
import racingcar.model.vo.Position;

public class Cars {
    private static final int MIN_CAR_COUNT = 2;
    private static final int MAX_CAR_COUNT = 10;

    private final List<Car> cars;

    private Cars(final List<Car> cars) {
        validateCarCount(cars);
        validateDuplicateCarNames(cars);
        this.cars = cars;
    }

    public static Cars of(final List<Car> cars) {
        return new Cars(cars);
    }

    public void moveAll(final MovingRule movingRule) {
        cars.forEach(car -> car.move(movingRule));
    }

    private void validateCarCount(final List<Car> cars) {
        if (cars.size() < MIN_CAR_COUNT) {
            throw new IllegalArgumentException("경주를 하기 위해서는 자동차가 최소 2대 이상 있어야해요.");
        }
        if (cars.size() > MAX_CAR_COUNT) {
            throw new IllegalArgumentException("자동차는 최대 10대까지 생성할 수 있어요.");
        }
    }

    private void validateDuplicateCarNames(final List<Car> cars) {
        final long uniqueNameCount = cars.stream()
                .map(Car::getName)
                .distinct()
                .count();

        if (uniqueNameCount != cars.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없어요.");
        }
    }

    public List<Car> findAllByPosition(final Position position) {
        return cars.stream()
                .filter(car -> car.isPositionAt(position))
                .toList();
    }

    public Position getMaxPosition() {
        return cars.stream()
                .map(Car::getPosition)
                .max(Position::compareTo)
                .orElseThrow(() -> new IllegalArgumentException("자동차를 생성해주세요."));
    }

    public List<Car> getCars() {
        return cars;
    }
}
