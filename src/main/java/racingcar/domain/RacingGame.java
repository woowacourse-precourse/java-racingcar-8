package racingcar.domain;

import java.util.List;

public class RacingGame {

    private final List<Car> cars;

    public RacingGame(List<String> carNames) {
        this.cars = carNames.stream()
                .map(Car::new)
                .toList();
    }

    public void playRound() {
        for (Car car : cars) {
            car.move();
        }
    }

    public List<Car> getCars() {
        return cars;
    }

    public WinnerDeterminer getWinner() {
        return new WinnerDeterminer(cars);
    }
}
