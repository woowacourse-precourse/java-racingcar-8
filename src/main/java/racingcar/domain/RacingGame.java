package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final List<Car> cars;
    private final int attemptCount;

    public RacingGame(List<String> carNames, int attemptCount) {
        validateInputs(carNames, attemptCount);
        this.cars = createCars(carNames);
        this.attemptCount = attemptCount;
    }

    private void validateInputs(List<String> carNames, int attemptCount) {
        if (carNames == null || carNames.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해주세요.");
        }
        if (attemptCount <= 0) {
            throw new IllegalArgumentException("시도 횟수는 양수여야 합니다.");
        }
    }

    private List<Car> createCars(List<String> carNames) {
        List<Car> cars = new ArrayList<>();
        for (String name : carNames) {
            cars.add(new Car(name));
        }
        return cars;
    }

    public void playRound(MoveStrategy moveStrategy) {
        for (Car car : cars) {
            int randomValue = moveStrategy.generateRandomValue();
            car.move(randomValue);
        }
    }

    public List<String> getCarDisplayStrings() {
        return cars.stream()
                .map(Car::getDisplayString)
                .collect(java.util.stream.Collectors.toList());
    }

    public Winner getWinner() {
        return new Winner(cars);
    }

    public int getAttemptCount() {
        return attemptCount;
    }

    public List<Car> getCars() {
        return List.copyOf(cars);
    }
}
