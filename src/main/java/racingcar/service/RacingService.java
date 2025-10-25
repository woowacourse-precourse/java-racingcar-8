package racingcar.service;

import java.util.stream.IntStream;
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
        IntStream.range(0, count).forEach(i -> {
            cars.moveAll(randomNumber);
            consoleOutput.printResult(cars);
            System.out.println();
        });
    }
}
