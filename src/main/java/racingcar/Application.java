package racingcar;

import racingcar.controller.ControllerFactory;
import racingcar.controller.RacingCarController;

public class Application {
    public static void main(String[] args) {
        RacingCarController racingCarController = ControllerFactory.createController();
        racingCarController.run();
    }
}
