package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;

public class RacingGame {
    private List<Car> cars;

    public RacingGame(List<String> carNames, GameRule gameRule) {
        this.cars = carNames
                .stream()
                .peek(gameRule::validateCarName)
                .map(Car::new)
                .collect(Collectors.toList());
    }
}
