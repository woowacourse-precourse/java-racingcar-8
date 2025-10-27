package racingcar.controller;

import racingcar.global.util.InputParser;
import racingcar.model.Car;
import racingcar.model.RacingCars;
import racingcar.model.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

import static racingcar.view.OutputView.NEW_LINE;

public class GameController {

    private final InputView inputView;
    private final OutputView outputView;

    public GameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void startGame() {
        RacingGame racingGame = loadRacingGame();
        String roundResult = play(racingGame);
        List<Car> winners = racingGame.determineWinners();
        showGameResult(roundResult, winners);
    }

    private RacingGame loadRacingGame() {
        String carNameInput = inputView.getCarNameInput();
        RacingCars racingCars = createRacingCars(carNameInput);
        return new RacingGame(racingCars);
    }

    private RacingCars createRacingCars(String carNameInput) {
        List<Car> cars = new ArrayList<>();
        List<String> carNames = InputParser.parseCarNames(carNameInput);
        carNames.stream().map(Car::new).forEach(cars::add);
        return new RacingCars(cars);
    }

    private String play(RacingGame racingGame) {
        StringBuilder roundResult = new StringBuilder();
        int tryCount = InputParser.parseTryCount(inputView.getTryCountInput());

        // 시도 횟수만큼 레이싱 게임 반복
        for (int i = 0; i < tryCount; i++) {
            racingGame.decideRacingCarsMoveOrNot();
            roundResult.append(racingGame.getCurrentGameStatus()).append(NEW_LINE);
        }

        return roundResult.toString();
    }

    private void showGameResult(String roundResult, List<Car> winners) {
        outputView.printRoundResult(roundResult);
        outputView.printWinnerNames(winners);
    }

}
