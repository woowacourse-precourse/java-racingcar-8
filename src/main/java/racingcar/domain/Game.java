package racingcar.domain;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import racingcar.policy.MovePolicy;
import racingcar.policy.NumberGenerator;

public class Game {

    public static final int INVALID_REPEAT_TIME = 0;
    private final List<Car> cars;
    private final NumberGenerator numberGenerator;
    private final MovePolicy movePolicy;

    public Game(List<Car> cars, NumberGenerator numberGenerator, MovePolicy movePolicy) {
        validateInputs(cars, numberGenerator, movePolicy);
        this.cars = cars;
        this.numberGenerator = numberGenerator;
        this.movePolicy = movePolicy;
    }

    public void repeat(int times) {
        validateRepeatTimesIsBiggerThanZero(times);
        for (int i = 0; i < times; i++) {
            play();
        }
    }

    public void play() {
        for (Car car : cars) {
            int randomValue = numberGenerator.next();
            car.move(movePolicy.canMove(randomValue));
        }
    }

    public Map<String, Integer> snapshot() {
        return cars.stream()
                .collect(
                        Collectors.toMap(
                                Car::name,
                                Car::position,
                                (existing, replacement) -> existing,
                                LinkedHashMap::new
                        )
                );
    }

    public List<String> winners() {
        int max = getMaxPosition();
        return getWinnersList(max);
    }

    private List<String> getWinnersList(int max) {
        return cars.stream()
                .filter(c -> c.position() == max)
                .map(Car::name)
                .toList();
    }

    private int getMaxPosition() {
        return cars.stream()
                .mapToInt(Car::position)
                .max()
                .orElse(0);
    }

    private void validateRepeatTimesIsBiggerThanZero(int times) {
        if (times <= INVALID_REPEAT_TIME) {
            throw new IllegalArgumentException("반복 횟수는 1 이상이어야 합니다.");
        }
    }

    private void validateInputs(List<Car> cars, NumberGenerator numberGenerator, MovePolicy movePolicy) {
        validateCarsIsNullOrEmpty(cars);
        validateNumberGeneratorIsNull(numberGenerator);
        validateMovePolicyIsNull(movePolicy);
    }

    private void validateMovePolicyIsNull(MovePolicy movePolicy) {
        if (movePolicy == null) {
            throw new IllegalArgumentException("MovePolicy는 null일 수 없습니다.");
        }
    }

    private void validateNumberGeneratorIsNull(NumberGenerator numberGenerator) {
        if (numberGenerator == null) {
            throw new IllegalArgumentException("NumberGenerator는 null일 수 없습니다.");
        }
    }

    private void validateCarsIsNullOrEmpty(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException("자동차 리스트는 비어있을 수 없습니다.");
        }
    }
}
