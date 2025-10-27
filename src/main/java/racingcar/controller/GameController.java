package racingcar.controller;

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
        int rounds = gameManager.getRounds();

        outputView.printResultMessage();
        while (rounds > 0) {
            gameManager.playRound();
            Cars currentCars = gameManager.getCurrentCars();
            outputView.printCarsState(currentCars);
            rounds--;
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
        try {
            return Integer.parseInt(userInput);
        } catch (NumberFormatException e) {
            String message = "시도 횟수는 자연수만 입력 가능합니다.";
            throw new IllegalArgumentException(message);
        }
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
