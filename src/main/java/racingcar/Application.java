package racingcar;

import racingcar.controller.RacingController;

public class Application {
    public static void main(String[] args) {
        RacingController racingController = RacingConfig.createCarFactory();
        racingController.run();
    }
}
