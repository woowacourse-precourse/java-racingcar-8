package racingcar.controller;

import racingcar.domain.Car;
import racingcar.util.MoveChecker;
import racingcar.util.RandomNumberGenerator;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class RacingGameController {
    public void playGame(List<Car> cars, int attemptsInt) {
        OutputView.printResultTitle();

        for (int round = 0; round < attemptsInt; round++) {
            playRound(cars);
            OutputView.printRoundResult(cars);
        }

        int winnerLocation = selectWinnersLocation(cars);
        List<String> winners = selectWinners(winnerLocation, cars);

        OutputView.printResult(winners);
    }

    private void playRound(List<Car> cars) {
        cars.forEach(this::moveIfPossible);
    }

    private void moveIfPossible(Car car) {
        int number = RandomNumberGenerator.get();

        if (MoveChecker.canMove(number))
            car.move();
    }

    private int selectWinnersLocation(List<Car> cars) {
        int winnerLocation = Integer.MIN_VALUE;
        for (Car car : cars) {
            if (car.getLocation() > winnerLocation) {
                winnerLocation = car.getLocation();
            }
        }
        return winnerLocation;
    }

    private List<String> selectWinners(int winnerLocation, List<Car> cars) {
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getLocation() == winnerLocation) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}
