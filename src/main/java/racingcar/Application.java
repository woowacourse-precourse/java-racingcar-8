package racingcar;

import racingcar.controller.RacingController;
import racingcar.controller.View;
import racingcar.service.RacingService;

public class Application {
    public static void main(String[] args) {
        View view = new View();
        RacingService racingService = new RacingService();
        RacingController racingController = new RacingController(view,racingService);
        racingController.doRacingGame();
    }
}
