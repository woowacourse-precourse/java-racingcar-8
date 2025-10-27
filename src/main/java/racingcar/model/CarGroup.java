package racingcar.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CarGroup {

    private static final String INVALID_SIZE = "자동차가 한 대 이상 필요합니다";
    private static final String INVALID_NOT_NULL = "자동차는 null일 수 없습니다.";
    private static final String DUPLICATE_CAR_NAME = "자동차 이름은 중복될 수 없습니다.";
    private static final String INVALID_NAME_BLANK = "자동차 이름은 공백일 수 없습니다.";

    private final List<Car> carGroup;

    private CarGroup(List<Car> carGroup) {
        validateCarList(carGroup);
        this.carGroup = List.copyOf(carGroup);
    }

    public static CarGroup of(List<Car> cars) {
        return new CarGroup(cars);
    }

    public static CarGroup from(List<String> carNames) {
        validateNameList(carNames);

        return new CarGroup(carNames.stream()
                .map(Car::of)
                .toList());
    }

    public void moveAll(RandomNumber randomNumber) {
        for (Car car : carGroup) {
            car.move(randomNumber);
        }
    }

    public List<String> findWinner() {
        int max = getMaxPosition();

        return carGroup.stream()
                .filter(car -> car.getPosition() == max)
                .map(Car::getName)
                .toList();
    }

    public List<Car> asList() {
        return List.copyOf(carGroup);
    }

    private static void validateCarList(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException(INVALID_SIZE);
        }
        for (Car car : cars) {
            if (car == null) {
                throw new IllegalArgumentException(INVALID_NOT_NULL);
            }
        }
    }

    private static void validateNameList(List<String> carNames) {
        if (carNames == null || carNames.isEmpty()) {
            throw new IllegalArgumentException(INVALID_SIZE);
        }

        validateBlankNames(carNames);
        validateDuplicateNames(carNames);
    }

    private static void validateBlankNames(List<String> carNames) {
        for (String name : carNames) {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException(INVALID_NAME_BLANK);
            }
        }
    }

    private static void validateDuplicateNames(List<String> carNames) {
        Set<String> uniqueNames = new HashSet<>();
        for (String name : carNames) {
            String trimmedName = name.trim();
            if (!uniqueNames.add(trimmedName)) {
                throw new IllegalArgumentException(DUPLICATE_CAR_NAME);
            }
        }
    }

    private int getMaxPosition() {
        return carGroup.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

}
