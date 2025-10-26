package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;

public class RacingGame {
    private final List<Car> cars;
    private final GameRule gameRule;

    public RacingGame(List<String> carNames, GameRule gameRule) {
        this.cars = carNames
                .stream()
                .peek(gameRule::validateCarName)
                .map(Car::new)
                .collect(Collectors.toList());
        this.gameRule = gameRule;
    }

    public void runRound() {
        for (Car car : cars) {
            if (gameRule.canMove()) {
                car.move();
            }
        }
    }

    public List<Car> getCars() {
        return cars;
    }

    public List<Car> findWinners() {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .collect(Collectors.toList());
    }
}
