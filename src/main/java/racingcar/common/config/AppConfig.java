package racingcar.common.config;

import racingcar.controller.RacingCarController;
import racingcar.domain.RacingGame;
import racingcar.service.RacingCarService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class AppConfig {

    private static final AppConfig INSTANCE = new AppConfig();

    private AppConfig() {

    }

    public static AppConfig getInstance() {
        return INSTANCE;
    }

    public RacingCarController raceCarController() {
        return new RacingCarController(inputView(), racingCarService());
    }

    private InputView inputView() {
        return new InputView();
    }

    private OutputView outputView() {
        return new OutputView();
    }

    private RacingCarService racingCarService() {
        return new RacingCarService(racingGame());
    }

    private RacingGame racingGame() {
        return new RacingGame(outputView());
    }
}

