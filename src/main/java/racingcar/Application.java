package racingcar;

import racingcar.controller.CarController;
import racingcar.service.CarService;
import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;
import racingcar.view.InputProvider;
import racingcar.view.Validate;

public class Application {
    public static void main(String[] args) {
        InputProvider inputProvider = new InputProvider();
        Validate validate = new Validate();
        ConsoleInput consoleInput = new ConsoleInput(inputProvider, validate);
        ConsoleOutput consoleOutput = new ConsoleOutput();
        CarService carService = new CarService(consoleOutput);
        CarController carController = new CarController(consoleInput, consoleOutput, carService);

        carController.run();
    }
}
