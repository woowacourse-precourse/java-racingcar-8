package racingcar;

import racingcar.controller.RacingGameController;
import racingcar.service.RacingGameService;

public class Application {

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        RacingGameController racingGameController = new RacingGameController(
            new RacingGameService());

        racingGameController.run();
    }
}
