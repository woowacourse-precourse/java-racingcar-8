package racingcar.domain;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import racingcar.exception.ErrorCode;

public class Participants {

    private static final String LINE_BREAK = "\n";

    private final List<Car> cars;

    public Participants(List<Car> cars) {
        validate(cars);
        this.cars = cars;
    }

    private void validate(List<Car> cars) {
        validateNullOrEmpty(cars);
        validateDuplicateName(cars);
    }

    private void validateNullOrEmpty(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException(ErrorCode.NULL_OR_EMPTY_CARS.message());
        }
    }

    /**
     * cars의 이름을 하나씩 순회하면서, 이전에 본 적이 있는 이름이 또 나오면, 중복된 이름 존재 (예외 발생)
     * @param cars 참가자 Car 리스트
     */
    private void validateDuplicateName(List<Car> cars) {
        Set<String> seen = new HashSet<>();
        boolean hasDuplicate = cars.stream()
                .map(Car::getName)
                .anyMatch(name -> !seen.add(name));

        if (hasDuplicate) {
            throw new IllegalArgumentException(ErrorCode.DUPLICATED_CAR_NAME.message());
        }
    }

    public void tryToMoveForEach() {
        cars.forEach(Car::tryToMove);
    }

    /**
     * 가장 멀리 간 차를 구하고, 해당 차와 거리가 동일한 모든 차의 리스트를 구하는 함수
     * @return 가장 멀리 간 Car 리스트
     */
    public List<Car> frontRunners() {
        Car furthest = Collections.max(cars);
        return cars.stream()
                .filter(car -> car.compareTo(furthest) == 0)
                .toList();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Car car : cars) {
            sb.append(car.toString()).append(LINE_BREAK);
        }
        return sb.toString();
    }
}
