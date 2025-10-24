package racingcar.controller;

import racingcar.model.Cars;
import racingcar.service.RacingService;
import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;

public class RacingController {

    private final ConsoleInput consoleInput;
    private final ConsoleOutput consoleOutput;
    private final RacingService racingService;

    public RacingController(ConsoleInput consoleInput, ConsoleOutput consoleOutput, RacingService racingService) {
        this.consoleInput = consoleInput;
        this.consoleOutput = consoleOutput;
        this.racingService = racingService;
    }

    public void run() {
        consoleOutput.printStartMessage();

        Cars cars = getCarNamesFromUser();
        int count = getMoveCountFromUser();

        startRacing(cars, count);

        consoleOutput.printWinner(cars);
    }

    private Cars getCarNamesFromUser() {
        return consoleInput.inputCarName();
    }

    private int getMoveCountFromUser() {
        consoleOutput.printCountMessage();
        return consoleInput.inputCount();
    }

    private void startRacing(Cars cars, int count) {
        consoleOutput.printResultMessage();
        racingService.range(cars, count);
    }
}
