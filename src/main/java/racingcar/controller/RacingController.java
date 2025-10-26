package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.RacingGame;
import racingcar.util.Parser;
import racingcar.util.Validator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class RacingController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        List<Car> cars = createCars();
        int attemptCount = getAttemptCount();
        RacingGame game = new RacingGame(cars, attemptCount);

        playGame(game);
        announceWinners(game);
    }

    private List<Car> createCars() {
        List<String> parsedCarNames = Parser.parseCarNames(readCarNames());
        Validator.validateCarNames(parsedCarNames);
        return createCarList(parsedCarNames);
    }

    private String readCarNames() {
        outputView.printCarNamePrompt();
        return inputView.readCarNameString();
    }

    private List<Car> createCarList(List<String> parsedCarNames) {
        List<Car> cars = new ArrayList<>();

        for (String carName : parsedCarNames) {
            cars.add(new Car(carName));
        }

        return cars;
    }

    private int getAttemptCount() {
        outputView.printAttemptCountPrompt();
        String attemptCount = inputView.readAttemptCountString();
        Validator.validateAttemptCount(attemptCount);
        return Integer.parseInt(attemptCount);
    }

    private void playGame(RacingGame game) {
        outputView.printStartMessage();

        while (!game.isFinished()) {
            game.playRound();
            outputView.printRoundResult(game.getCars());
        }
    }

    private void announceWinners(RacingGame game) {
        outputView.printWinners(game.getWinnerNames());
    }
}
