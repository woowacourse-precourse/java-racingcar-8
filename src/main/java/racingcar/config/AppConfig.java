package racingcar.config;

import racingcar.domain.repository.Repository;
import racingcar.web.controller.CarController;
import racingcar.domain.repository.CarRepository;
import racingcar.domain.service.CarService;

public class AppConfig {


    private static final AppConfig appConfig = new AppConfig();

    private AppConfig(){};

    public static AppConfig getAppConfig() {
        return appConfig;
    }

    private final Repository carRepository = new CarRepository();
    private final CarService carService = new CarService(carRepository);
    private final CarController carController = new CarController(carService);

    public CarController getCarController() {
        return carController;
    }


}
