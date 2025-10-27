package racingcar.config;

import racingcar.controller.RacingController;
import racingcar.service.CarService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingConfig {

    public RacingController racingController() {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        CarService carService = new CarService();

        return new RacingController(carService, inputView, outputView);
    }
}
