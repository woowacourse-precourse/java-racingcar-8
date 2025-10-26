package racingcar;

import racingcar.controller.RacingController;

public class Application {
    public static void main(final String[] args) {
        final RacingController racingController = new RacingController();
        racingController.run();
    }
}
