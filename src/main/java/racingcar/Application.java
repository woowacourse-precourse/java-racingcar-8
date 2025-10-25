package racingcar;

import racingcar.controller.RacingCarController;
import racingcar.view.InputView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String inputCarNames = InputView.inputCarNames();
        String inputAttemptCount = InputView.inputAttemptCount();

        RacingCarController racingCarController = new RacingCarController();
        racingCarController.start(inputCarNames, inputAttemptCount);



    }
}
