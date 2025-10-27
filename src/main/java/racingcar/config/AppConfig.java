package racingcar.config;

import racingcar.application.RacingGame;
import racingcar.controller.RacingCarController;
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
        return new RacingCarController(inputView(), racingGame());
    }

    private InputView inputView() {
        return new InputView();
    }

    private OutputView outputView() {
        return new OutputView();
    }


    private RacingGame racingGame() {
        return new RacingGame(outputView());
    }
}

