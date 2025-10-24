package racingcar.controller;

import racingcar.util.InputNamesSplitter;
import racingcar.domain.CarRacingManager;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class CarRacingController {

    public void startRace() {
        List<String> carNames = InputNamesSplitter.getSplitNames(InputView.inputCarNames());
        CarRacingManager carRacingManager = new CarRacingManager(carNames);

        int rounds = InputView.inputTryingCount();

        OutputView.printResultMessage();
        for (int i = 0; i < rounds; i++) {
            carRacingManager.playRound();
            carRacingManager.getCars().forEach(OutputView::printCarStatus);
            OutputView.printEmptyLine();
        }
        OutputView.printWinner(carRacingManager.getWinners());
    }
}
