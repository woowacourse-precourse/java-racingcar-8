package racingcar.model;

import racingcar.model.exception.CarNamesDuplicatedException;
import racingcar.model.vo.CarName;

import java.util.List;

public class Cars {
    public static final String DUPLICATE_CAR_NAME_ERROR_MESSAGE = "자동차의 이름은 중복될 수 없습니다";
    private final List<Car> cars;

    private Cars(final List<Car> cars) {
        this.cars = List.copyOf(cars);
    }

    public static Cars of(final List<String> rawCarNames) {
        List<CarName> carNames = getRawNamesToCarNames(rawCarNames);
        validateDuplicatedCarNames(carNames);
        return new Cars(carNames.stream().map(Car::of).toList());
    }

    private static List<CarName> getRawNamesToCarNames(final List<String> rawCarNames) {
        return rawCarNames.stream().map(CarName::of).toList();
    }

    private static void validateDuplicatedCarNames(final List<CarName> carNames) {
        long distinctCount = getDistinctCount(carNames);
        if (isNotSameSize(carNames, distinctCount)) {
            throw new CarNamesDuplicatedException(DUPLICATE_CAR_NAME_ERROR_MESSAGE);
        }
    }

    private static long getDistinctCount(final List<CarName> carNames) {
        return carNames.stream()
                .distinct()
                .count();
    }

    private static boolean isNotSameSize(final List<CarName> carNames, final long distinctCount) {
        return distinctCount != carNames.size();
    }

    public List<Car> asList() {
        return cars;
    }

    public boolean containCarName(final CarName name) {
        return cars.stream().anyMatch(car -> car.getName().equals(name));
    }

    public int count() {
        if (cars.isEmpty())
            return 0;
        return cars.size();
    }

}
