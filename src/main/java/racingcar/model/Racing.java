package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Arrays;
import java.util.List;

public class Racing {

    private static final String NOT_POSITIVE_INTEGER_MESSAGE = "라운드 수가 양의 정수가 아닙니다.";
    private static final String DUPLICATE_NAME_MESSAGE = "중복된 이름이 있습니다.";
    private static final String NAME_DELIMITER = ",";
    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;
    private static final int MOVE_THRESHOLD = 4;

    private final List<Car> cars;
    private final int roundCount;

    public Racing(List<Car> cars, int roundCount) {
        this.cars = validateDuplicateNames(cars);
        this.roundCount = validateRoundCount(roundCount);
    }

    public List<Car> getCars() {
        return cars;
    }

    public int getRoundCount() {
        return roundCount;
    }

    public Racing playRound() {
        List<Car> movedCars = cars.stream()
                .map(this::moveCar)
                .toList();
        return new Racing(movedCars, roundCount);
    }

    private Car moveCar(Car car) {
        if (Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX) >= MOVE_THRESHOLD) {
            return car.increaseMoveCount();
        }
        return car;
    }

    public List<Car> getWinners() {
        int maxCount = getMaxMoveCount();

        return cars.stream()
                .filter(car -> car.getMoveCount() == maxCount)
                .toList();
    }

    private int getMaxMoveCount() {
        return cars.stream()
                .mapToInt(Car::getMoveCount)
                .max()
                .orElse(0);
    }

    private int validateRoundCount(int roundCount) {
        if (roundCount < 1) {
            throw new IllegalArgumentException(NOT_POSITIVE_INTEGER_MESSAGE);
        }
        return roundCount;
    }

    private List<Car> validateDuplicateNames(List<Car> cars) {
        if (cars.size() != cars.stream().map(Car::getName).distinct().count()) {
            throw new IllegalArgumentException(DUPLICATE_NAME_MESSAGE);
        }
        return cars;
    }

    public static Racing fromInput(String names, int round) {
        List<Car> cars = Arrays.stream(names.split(NAME_DELIMITER))
                .map(name -> new Car(name.trim(), 0))
                .toList();

        return new Racing(cars, round);
    }
}
