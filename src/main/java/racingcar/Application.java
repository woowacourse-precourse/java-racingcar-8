package racingcar;

import racingcar.controller.RacingCarController;
import racingcar.util.CarNameParser;
import racingcar.view.InputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String inputCarNames = InputView.inputCarNames();
        List<String> carNames = CarNameParser.parseCarNames(inputCarNames);

        System.out.println(carNames);

        RacingCarController racingCarController = new RacingCarController();
        racingCarController.start(carNames);

        int inputAttemptCount = InputView.inputAttemptCount();

    }
}
