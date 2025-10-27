package racingcar.controller;

import java.util.List;
import racingcar.controller.dto.RaceResult;
import racingcar.domain.entity.Cars;
import racingcar.domain.vo.AttemptCount;
import racingcar.domain.vo.Name;
import racingcar.io.InputHandler;
import racingcar.io.OutputHandler;
import racingcar.policy.MoveStrategy;
import racingcar.service.Race;

public class CarRaceRunner {

    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;
    private final MoveStrategy moveStrategy;

    public CarRaceRunner(InputHandler inputHandler, OutputHandler outputHandler, MoveStrategy moveStrategy) {
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
        this.moveStrategy = moveStrategy;
    }

    public void run() {
        outputHandler.printAskName();
        List<Name> names =  inputHandler.parseNames();
        Cars cars = Cars.from(names);

        outputHandler.printAskAttempts();
        AttemptCount attemptCount = inputHandler.readAttemptCount();

        Race race = new Race(cars, moveStrategy);
        RaceResult raceResult = race.play(attemptCount);

        outputHandler.printRaceResult(raceResult);
    }
}
