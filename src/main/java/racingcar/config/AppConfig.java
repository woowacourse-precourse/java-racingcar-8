package racingcar.config;

import racingcar.controller.CarController;
import racingcar.repository.CarRepository;
import racingcar.service.CarService;
import racingcar.util.Validator;
import racingcar.view.PrintProxy;
import racingcar.view.PrintTarget;

public class AppConfig {


    private static final AppConfig appConfig = new AppConfig();

    private AppConfig(){};

    public static AppConfig getAppConfig() {
        return appConfig;
    }

    private final CarRepository carRepository = new CarRepository();
    private final Validator validator = new Validator();
    private final PrintTarget printTarget = new PrintTarget();
    private final PrintProxy printProxy = new PrintProxy(printTarget, carRepository);
    private final CarService carService = new CarService(carRepository,validator, printProxy);
    private final CarController carController = new CarController(carService, printProxy);


    public CarController getCarController() {
        return carController;
    }


}
