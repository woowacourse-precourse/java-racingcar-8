package racingcar;

import racingcar.controller.RacingGameController;
import racingcar.service.RacingGameService;
import racingcar.service.RacingGameServiceImpl;

public class Application {
    public static void main(String[] args) {
        RacingGameService service = new RacingGameServiceImpl();
        new RacingGameController(service).run();
    }
}
