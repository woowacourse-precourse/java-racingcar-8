package racingcar.config;

import racingcar.domain.repository.Repository;
import racingcar.presentation.controller.RacingGameController;
import racingcar.domain.repository.RaceRepository;
import racingcar.domain.service.RacingGameService;

public class AppConfig {


    private static final AppConfig appConfig = new AppConfig();

    private AppConfig(){};

    public static AppConfig getAppConfig() {
        return appConfig;
    }

    private final Repository carRepository = new RaceRepository();
    private final RacingGameService carService = new RacingGameService(carRepository);
    private final RacingGameController carController = new RacingGameController(carService);

    public RacingGameController getCarController() {
        return carController;
    }


}
