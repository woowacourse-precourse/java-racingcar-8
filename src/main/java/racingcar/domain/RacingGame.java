package racingcar.domain;

import racingcar.utils.RandomUtil;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RacingGame {
    private final List<Car> cars;

    public RacingGame(String[] names) {
        this.cars = Arrays.stream(names)
                .map(String::trim)
                .map(Car::new)
                .collect(Collectors.toList());
    }

    public void race(int roundCount) {
        OutputView.printResultTitle();
        for (int i = 0; i < roundCount; i++) {
            playRound();
            OutputView.printRoundResult(cars);
        }
    }

    private void playRound() {
        for (Car car : cars) {
            car.move(RandomUtil.getRandomNumber());
        }
    }

    public List<String> getWinners() {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.isWinner(maxPosition))
                .map(Car::getName)
                .collect(Collectors.toList());
    }
}
