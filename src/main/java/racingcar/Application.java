package racingcar;

import racingcar.controller.GameController;
import racingcar.view.InputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        List<String> carNames = inputView.getCarNames();
        int attemptCount = inputView.getAttemptCount();

        GameController gameController = new GameController();
        gameController.runRace(carNames, attemptCount);
    }
}
