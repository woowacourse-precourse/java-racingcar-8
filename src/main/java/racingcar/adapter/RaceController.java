package racingcar.adapter;

import racingcar.application.provided.InputParser;
import racingcar.domain.CarRecordDto;
import racingcar.domain.Race;

import java.util.List;

public class RaceController {
    private Race race;
    private ConsoleOutputHandler consoleOutputHandler;

    public RaceController(ConsoleInputHandler consoleInputHandler, InputParser inputParser, ConsoleOutputHandler consoleOutputHandler){
        String carsNameInput = consoleInputHandler.readCarsNameInput();
        String tryNumberInput = consoleInputHandler.readTryNumberInput();
        this.race = inputParser.parse(carsNameInput,tryNumberInput);
        this.consoleOutputHandler = consoleOutputHandler;
    }

    public void play() {
        List<CarRecordDto> result = race.play();
        consoleOutputHandler.printResult(result);
        consoleOutputHandler.printWinner(result);
    }
}
