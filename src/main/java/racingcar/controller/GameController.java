package racingcar.controller;

import racingcar.constants.Messages;
import racingcar.domain.Cars;
import racingcar.domain.InputValidator;
import racingcar.service.GameManager;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class GameController {
    private final InputView inputView;
    private final OutputView outputView;

    public GameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        GameManager gameManager = gameReady();
        play(gameManager);
        finish(gameManager);
    }

    private void finish(GameManager gameManager) {
        Cars winnerCars = gameManager.getWinnerCars();
        outputView.printWinner(winnerCars);
    }

    private void play(GameManager gameManager) {

        outputView.printResultMessage();
        while (gameManager.hasMoreRounds()) {
            gameManager.playRound();
            Cars currentCars = gameManager.getCurrentCars();
            outputView.printCarsState(currentCars);
        }
    }


    private GameManager gameReady() {
        String userInput = readCarName();
        Cars cars = Cars.from(userInput);
        String userInput2 = readRounds();
        int rounds = parseStringToRounds(userInput2);
        return new GameManager(cars, rounds);
    }

    private int parseStringToRounds(String userInput) {
        int rounds = Integer.parseInt(userInput);
        if (rounds <= 0) {
            throw new IllegalArgumentException(Messages.ROUNDS_POSITIVE_INTEGER_ERROR.get());
        }
        return rounds;
    }

    private String readRounds() {
        outputView.requestRounds();
        String userInput = inputView.readLine().strip();
        InputValidator.validateRoundsInput(userInput);
        return userInput;
    }

    private String readCarName() {
        outputView.requestCarNames();
        String userInput = inputView.readLine().strip();
        InputValidator.validateCarNamesInput(userInput);
        return userInput;
    }

}
