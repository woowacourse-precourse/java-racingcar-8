package racingcar.config;

import racingcar.controller.RacingController;
import racingcar.model.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class AppConfig {

    public RacingController racingController() {
        return new RacingController(inputView(), outputView(), racingService());
    }

    public InputView inputView() {
        return new InputView();
    }

    public OutputView outputView() {
        return new OutputView();
    }

    public RacingService racingService() {
        return new RacingService();
    }
}
