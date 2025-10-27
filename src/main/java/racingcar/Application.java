package racingcar;

import racingcar.config.RacingConfig;
import racingcar.controller.RacingController;

public class Application {
    public static void main(String[] args) {
        RacingConfig racingConfig = new RacingConfig();
        RacingController racingController = racingConfig.racingController();
        racingController.start();
    }
}
