package racingcar;

import racingcar.controller.RacingcarController;
import racingcar.service.CarService;
import racingcar.service.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;


public class Application {

    public static void main(String[] args) {
        RacingcarController racingcarController = new RacingcarController(
                new CarService(),
                new RacingService(),
                new InputView(),
                new OutputView()
        );
        racingcarController.run();
    }
}
