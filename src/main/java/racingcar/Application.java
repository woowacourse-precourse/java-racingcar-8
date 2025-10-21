package racingcar;

import racingcar.controller.RacingController;
import racingcar.service.RacingService;
import racingcar.service.number.RandomNumberGenerator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        try {
            RacingController controller = new RacingController(
                    new InputView(),
                    new OutputView(),
                    new RacingService(new RandomNumberGenerator())
            );
            controller.run();
        } catch (IllegalArgumentException e) {
            //예외시 종료.
        }
    }
}
