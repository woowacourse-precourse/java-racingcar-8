package racingcar.controller;

import racingcar.global.util.InputParser;
import racingcar.model.Car;
import racingcar.model.RacingCars;
import racingcar.model.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

import static racingcar.view.ViewMessage.RACING_RESULT_INFO;

public class GameController {

    private final InputView inputView;
    private final OutputView outputView;

    public GameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void startGame() {
        RacingGame racingGame = loadRacingGame();
        String roundResult = racingGame.play();
        List<Car> winners = racingGame.determineWinners();
        printGameResult(roundResult, winners);
    }

    private RacingGame loadRacingGame() {
        String carNameInput = inputView.getCarNameInput();
        RacingCars racingCars = createRacingCars(carNameInput);

        String tryCountInput = inputView.getTryCountInput();
        int tryCount = InputParser.parseTryCount(tryCountInput);

        return new RacingGame(racingCars, tryCount);
    }

    private RacingCars createRacingCars(String carNameInput) {
        List<Car> cars = new ArrayList<>();
        List<String> carNames = InputParser.parseCarNames(carNameInput);
        carNames.stream().map(Car::new).forEach(cars::add);
        return new RacingCars(cars);
    }

    private void printGameResult(String roundResult, List<Car> winners) {
        outputView.printGameResult(RACING_RESULT_INFO.getMessage() + roundResult);
        outputView.printWinnerNames(winners);
    }

}
