package racingcar;

import controller.RacingController;
import domain.InputValidator;
import repository.CarRepository;
import service.RacingService;
import view.ConsoleView;

public class Application {
    public static void main(String[] args) {
        ConsoleView consoleView = new ConsoleView();
        CarRepository carRepository = new CarRepository();
        InputValidator inputValidator = new InputValidator();
        RacingService racingService = new RacingService(carRepository, inputValidator);
        RacingController racingController = new RacingController(consoleView, racingService);

        racingController.run();
    }
}
