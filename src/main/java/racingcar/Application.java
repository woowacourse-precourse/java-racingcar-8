package racingcar;

import racingcar.controller.GameController;
import racingcar.io.InputManager;
import racingcar.io.OutputManager;
import racingcar.model.CarEntries;

public class Application {
    public static void main(String[] args) {
        InputManager inputManager = new InputManager();
        OutputManager outputManager = new OutputManager();
        CarEntries carEntries = new CarEntries();

        GameController gameController = new GameController(inputManager,  outputManager, carEntries);
        gameController.run();
    }
}
