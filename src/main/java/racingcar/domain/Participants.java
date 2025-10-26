package racingcar.domain;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import racingcar.exception.ErrorCode;

public class Participants {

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
     * cars의 이름으로 집합을 만들었을 때, 이름 집합의 크기와 cars 크기가 다르면, 이름 중복 존재
     * @param cars 참가자 Car 리스트
     */
    private void validateDuplicateName(List<Car> cars) {
        Set<String> nameSet = cars.stream()
                .map(Car::getName)
                .collect(Collectors.toSet());
        if (nameSet.size() != cars.size()) {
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
            sb.append(car.toString()).append("\n");
        }
        return sb.toString();
    }
}
