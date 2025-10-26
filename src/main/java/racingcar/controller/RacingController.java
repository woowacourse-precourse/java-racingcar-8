package racingcar.controller;

import java.util.ArrayList;
import java.util.List;

import camp.nextstep.edu.missionutils.Console;
import racingcar.constants.ErrorConstants;
import racingcar.model.Car;
import racingcar.validation.InputValidator;
import racingcar.view.RacingView;

public class RacingController {

    public void run() {
        try {
            final List<String> carNames = getCarNames();
            final int attemptCount = getAttemptCount();

            final RacingGame racingGame = new RacingGame(carNames, attemptCount);
            racingGame.play();

        } catch (final IllegalArgumentException e) {
            RacingView.printErrorMessage(e.getMessage());
            throw e;
        }
    }

    private List<String> getCarNames() {
        RacingView.printCarNameInputMessage();
        final String input = Console.readLine();
        return InputValidator.validateCarNames(input);
    }

    private int getAttemptCount() {
        RacingView.printAttemptCountInputMessage();
        final String input = Console.readLine();
        return InputValidator.validateAttemptCount(input);
    }

    private static class RacingGame {
        private final List<Car> cars;
        private final int attemptCount;

        public RacingGame(final List<String> carNames, final int attemptCount) {
            validateInput(carNames, attemptCount);
            this.cars = createCars(carNames);
            this.attemptCount = attemptCount;
        }

        private void validateInput(final List<String> carNames, final int attemptCount) {
            if (carNames == null || carNames.isEmpty()) {
                throw new IllegalArgumentException(ErrorConstants.EMPTY_CAR_NAMES_ERROR.getErrorMessage());
            }
            if (attemptCount <= 0) {
                throw new IllegalArgumentException(ErrorConstants.INVALID_ATTEMPT_COUNT_ERROR.getErrorMessage());
            }
        }

        private List<Car> createCars(final List<String> carNames) {
            final List<Car> carList = new ArrayList<>();
            for (final String name : carNames) {
                carList.add(new Car(name.trim()));
            }
            return carList;
        }

        public void play() {
            RacingView.printExecutionResultMessage();
            for (int i = 0; i < attemptCount; i++) {
                playOneRound();
                RacingView.printRoundResult(cars);
            }
            printWinners();
        }

        private void playOneRound() {
            for (final Car car : cars) {
                car.move();
            }
        }

        private void printWinners() {
            final List<String> winners = findWinners();
            RacingView.printWinners(winners);
        }

        private List<String> findWinners() {
            final int maxPosition = findMaxPosition();
            final List<String> winners = new ArrayList<>();

            for (final Car car : cars) {
                if (car.getPosition() == maxPosition) {
                    winners.add(car.getName());
                }
            }

            return winners;
        }

        private int findMaxPosition() {
            return cars.stream()
                    .mapToInt(Car::getPosition)
                    .max()
                    .orElse(0);
        }
    }
}
