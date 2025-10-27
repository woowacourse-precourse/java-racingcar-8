package racingcar.config;

import racingcar.controller.GameManager;
import racingcar.domain.car.CarFactory;
import racingcar.view.ApplicationView;
import racingcar.view.InputReader;
import racingcar.view.OutputWriter;

public class ApplicationConfig {

    private static final ApplicationConfig INSTANCE = new ApplicationConfig();

    private ApplicationConfig() {

    }

    public static ApplicationConfig getInstance() {
        return INSTANCE;
    }

    public GameManager gameManager() {
        return new GameManager(applicationView(), carFactory());
    }

    private CarFactory carFactory() {
        return new CarFactory();
    }

    private ApplicationView applicationView() {
        return new ApplicationView(inputReader(), outputWriter());
    }

    private InputReader inputReader() {
        return new InputReader();
    }

    private OutputWriter outputWriter() {
        return new OutputWriter();
    }

}
