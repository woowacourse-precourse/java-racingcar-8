package racingcar;

import racingcar.adapter.ConsoleInputHandler;
import racingcar.adapter.ConsoleOutputHandler;
import racingcar.adapter.RaceController;
import racingcar.application.provided.InputParser;

import static racingcar.config.AppConfig.inputParser;

public class Application {
    public static void main(String[] args) {
        ConsoleInputHandler consoleInputHandler = new ConsoleInputHandler();
        ConsoleOutputHandler consoleOutputHandler = new ConsoleOutputHandler();
        InputParser inputParser = inputParser();
        RaceController raceController = new RaceController(consoleInputHandler, inputParser, consoleOutputHandler);
        raceController.play();
    }
}
