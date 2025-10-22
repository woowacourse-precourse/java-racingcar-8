package racingcar;

import racingcar.controller.RacingController;
import racingcar.model.RandomNumber;
import racingcar.model.RandomNumberGenerator;
import racingcar.service.RacingService;
import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        ConsoleOutput consoleOutput = new ConsoleOutput();
        ConsoleInput consoleInput = new ConsoleInput();

        RandomNumber randomNumber = new RandomNumberGenerator();
        RacingService racingService = new RacingService(randomNumber, consoleOutput);

        RacingController controller = new RacingController(consoleInput, consoleOutput, racingService);
        controller.run();
    }
}
