package racingcar.service;

import java.util.stream.IntStream;
import racingcar.model.CarGroup;
import racingcar.model.RandomNumber;
import racingcar.view.ConsoleOutput;

public class RacingService {

    private final RandomNumber randomNumber;
    private final ConsoleOutput consoleOutput;

    public RacingService(RandomNumber randomNumber, ConsoleOutput consoleOutput) {
        this.randomNumber = randomNumber;
        this.consoleOutput = consoleOutput;
    }

    public void range(CarGroup carGroup, int count) {
        IntStream.range(0, count).forEach(i -> {
            carGroup.moveAll(randomNumber);
            consoleOutput.printResult(carGroup);
            System.out.println();
        });
    }
}
