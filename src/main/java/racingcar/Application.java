package racingcar;

import racingcar.adapter.ConsoleInputHandler;
import racingcar.adapter.ConsoleOutputHandler;
import racingcar.application.provided.InputParser;
import racingcar.application.provided.RaceStarter;
import racingcar.config.AppConfig;
import racingcar.domain.Race;


public class Application {
    public static void main(String[] args) {
        ConsoleInputHandler consoleInputHandler = new ConsoleInputHandler();
        ConsoleOutputHandler consoleOutputHandler = new ConsoleOutputHandler();
        InputParser inputParser = AppConfig.inputParser();

        String carsNameInput = consoleInputHandler.readCarsNameInput();
        String tryNumberInput = consoleInputHandler.readTryNumberInput();
        Race race = inputParser.parse(carsNameInput,tryNumberInput);

        RaceStarter raceStarter = AppConfig.raceStarter(consoleOutputHandler);
        raceStarter.startRace(race);
    }
}
