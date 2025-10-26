package racingcar;

import racingcar.controller.RacingController;
import racingcar.model.strategy.RacingRandomNumberGenerator;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        RacingController racingController = new RacingController(new RacingRandomNumberGenerator());
        racingController.run();
    }
}
