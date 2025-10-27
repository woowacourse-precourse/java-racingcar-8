package racingcar.model;

import racingcar.dto.CarStatus;
import racingcar.model.exception.CarNamesDuplicatedException;
import racingcar.model.exception.CarNamesEmptyException;
import racingcar.model.vo.CarName;
import racingcar.model.vo.Position;

import java.util.List;

public class Cars {
    public static final String DUPLICATE_CAR_NAME_ERROR_MESSAGE = "자동차의 이름은 중복될 수 없습니다";
    public static final String EMPTY_CAR_NAME_ERROR_MESSAGE = "자동차의 이름이 비어있습니다";

    private final List<Car> cars;

    private Cars(final List<Car> cars) {
        validateDuplicated(cars);
        this.cars = List.copyOf(cars);
    }

    public static Cars from(final List<String> rawCarNames) {
        validateEmpty(rawCarNames);
        List<CarName> carNames = getRawNamesToCarNames(rawCarNames);
        return new Cars(carNames.stream().map(Car::of).toList());
    }

    private static void validateEmpty(List<String> rawCarNames) {
        if (rawCarNames.isEmpty())
            throw new CarNamesEmptyException(EMPTY_CAR_NAME_ERROR_MESSAGE);
    }

    private static List<CarName> getRawNamesToCarNames(final List<String> rawCarNames) {
        return rawCarNames.stream()
                .map(CarName::of)
                .toList();
    }

    private static void validateDuplicated(final List<Car> cars) {
        long distinctCount = getDistinctCount(cars);
        if (isNotSameSize(cars, distinctCount)) {
            throw new CarNamesDuplicatedException(DUPLICATE_CAR_NAME_ERROR_MESSAGE);
        }
    }

    private static long getDistinctCount(final List<Car> cars) {
        return cars.stream()
                .map(Car::carName)
                .distinct()
                .count();
    }

    private static boolean isNotSameSize(final List<Car> cars, final long distinctCount) {
        return distinctCount != cars.size();
    }

    public void raceRound(final MoveStrategy moveStrategy) {
        cars.forEach(car -> car.moveIfPossible(moveStrategy));
    }

    public List<CarStatus> snapshot() {
        return cars.stream()
                .map(CarStatus::from)
                .toList();
    }

    public List<CarName> findWinners() {
        return findWinnerNames(findMaxPosition());
    }

    private Position findMaxPosition() {
        return cars.stream()
                .map(Car::position)
                .max(Position::compareTo)
                .orElse(Position.zero());
    }

    private List<CarName> findWinnerNames(final Position max) {
        return cars.stream()
                .filter(car -> car.isSamePosition(max))
                .map(Car::carName).toList();
    }

    public int count() {
        return cars.size();
    }
}
