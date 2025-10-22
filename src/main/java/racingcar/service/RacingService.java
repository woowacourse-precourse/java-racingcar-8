package racingcar.service;

import racingcar.model.Cars;
import racingcar.model.RandomNumber;
import racingcar.view.ConsoleOutput;

public class RacingService {

    private final RandomNumber randomNumber;
    private final ConsoleOutput consoleOutput;

    public RacingService(RandomNumber randomNumber, ConsoleOutput consoleOutput) {
        this.randomNumber = randomNumber;
        this.consoleOutput = consoleOutput;
    }

    public void range(Cars cars, int count) {
        for (int i = 0; i < count; i++) {
            cars.moveAll(randomNumber);

            consoleOutput.printResult(cars);
            System.out.println();
        }
    }
}
