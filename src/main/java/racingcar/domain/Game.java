package racingcar.domain;

import static racingcar.exception.ExceptionMessage.CAR_NAME_LIST_CANNOT_BE_EMPTY;
import static racingcar.exception.ExceptionMessage.INVALID_ROUND_COUNT;
import static racingcar.exception.ExceptionMessage.MOVE_POLICY_CANNOT_BE_NULL;
import static racingcar.exception.ExceptionMessage.NUMBER_GENERATOR_CANNOT_BE_NULL;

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
            throw new IllegalArgumentException(INVALID_ROUND_COUNT);
        }
    }

    private void validateInputs(List<Car> cars, NumberGenerator numberGenerator, MovePolicy movePolicy) {
        validateCarsIsNullOrEmpty(cars);
        validateNumberGeneratorIsNull(numberGenerator);
        validateMovePolicyIsNull(movePolicy);
    }

    private void validateMovePolicyIsNull(MovePolicy movePolicy) {
        if (movePolicy == null) {
            throw new IllegalArgumentException(MOVE_POLICY_CANNOT_BE_NULL);
        }
    }

    private void validateNumberGeneratorIsNull(NumberGenerator numberGenerator) {
        if (numberGenerator == null) {
            throw new IllegalArgumentException(NUMBER_GENERATOR_CANNOT_BE_NULL);
        }
    }

    private void validateCarsIsNullOrEmpty(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException(CAR_NAME_LIST_CANNOT_BE_EMPTY);
        }
    }
}
