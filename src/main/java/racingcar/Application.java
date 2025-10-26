package racingcar;

import racingcar.controller.RacingController;
import racingcar.service.RacingService;
import racingcar.service.number.RandomNumberGenerator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        RacingController controller = new RacingController(
                new InputView(),
                new OutputView(),
                new RacingService(new RandomNumberGenerator())
        );
        controller.run();
    }
}
