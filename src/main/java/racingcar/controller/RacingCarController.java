package racingcar.controller;

import java.util.List;
import racingcar.domain.Attempts;
import racingcar.domain.Car;
import racingcar.domain.CarNames;
import racingcar.domain.Cars;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingCarController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingCarController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void runGame() {
        CarNames carNames = getCarNames();
        Attempts attempts = getAttempts();
        Cars cars = new Cars(carNames);

        runGameRounds(cars, attempts);

        announceWinners(cars);
    }

    private CarNames getCarNames() {
        String carNamesInput = inputView.askForCarNames();
        return new CarNames(carNamesInput);
    }

    private Attempts getAttempts() {
        String attemptsInput = inputView.askForAttempts();
        return new Attempts(attemptsInput);
    }

    private void runGameRounds(Cars cars, Attempts attempts) {
        outputView.printResultMessage();
        for (int i = 0; i < attempts.getCount(); i++) {
            cars.playOneRound();
            printCurrentRoundResult(cars);
        }
    }

    private void printCurrentRoundResult(Cars cars) {
        List<Car> currentCars = cars.getCars();
        for (Car car : currentCars) {
            String name = car.getName();
            int position = car.getPosition().getValue();
            outputView.printCarPosition(name, position);
        }
        outputView.printBlankLine();
    }

    private void announceWinners(Cars cars) {
        List<String> winners = cars.findWinners();
        outputView.printWinners(winners);
    }
}
