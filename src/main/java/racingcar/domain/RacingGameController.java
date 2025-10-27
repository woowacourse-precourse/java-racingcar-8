package racingcar.domain;

import racingcar.util.MoveChecker;
import racingcar.util.RandomNumberGenerator;
import racingcar.view.OutputView;

import java.util.List;

public class RacingGameController {
    public void playGame(List<Car> cars, int attemptsInt) {
        OutputView.printResultTitle();

        for (int round = 0; round < attemptsInt; round++) {
            playRound(cars);
            OutputView.printRoundResult(cars);
        }
    }

    private void playRound(List<Car> cars) {
        cars.forEach(this::moveIfPossible);
    }

    private void moveIfPossible(Car car) {
        int number = RandomNumberGenerator.get();

        if (MoveChecker.canMove(number))
            car.move();
    }
}
