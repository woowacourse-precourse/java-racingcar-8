package racingcar;

import racingcar.controller.RacingCarController;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        try {
            String inputCarNames = InputView.inputCarNames();
            int inputAttemptCount = InputView.inputAttemptCount();

            RacingCarController racingCarController = new RacingCarController();
            racingCarController.start(inputCarNames, inputAttemptCount);
        } catch (IllegalArgumentException e) {
            OutputView.printErrorMessage(e.getMessage());
            throw e;
        }

    }
}
