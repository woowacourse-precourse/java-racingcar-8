package racingcar.interfaces.adapter.inbound.controller;

import racingcar.application.port.inbound.CreateCarUseCase;
import racingcar.application.port.inbound.RacingUseCase;
import racingcar.domain.car.Name;
import racingcar.interfaces.adapter.inbound.input.RaceConsoleInput;
import racingcar.domain.car.Cars;
import racingcar.domain.race.RaceResult;
import racingcar.domain.race.TryCount;
import racingcar.interfaces.adapter.outbound.output.ConsoleRacePresenter;

import java.util.List;


public class RacingCarController {
    private final RaceConsoleInput consoleInput;
    private final CreateCarUseCase createCarUseCase;
    private final RacingUseCase racingUseCase;
    private final ConsoleRacePresenter consoleRacePresenter;

    public RacingCarController(RaceConsoleInput consoleInput, CreateCarUseCase createCarUseCase, RacingUseCase racingUseCase, ConsoleRacePresenter consoleRacePresenter) {
        this.consoleInput = consoleInput;
        this.createCarUseCase = createCarUseCase;
        this.racingUseCase = racingUseCase;
        this.consoleRacePresenter = consoleRacePresenter;
    }

    public void run() {
        Cars cars = createCars();
        TryCount tryCount = createTryCount();
        RaceResult raceResult = racingUseCase.process(cars, tryCount);
        consoleRacePresenter.racingResult(raceResult);
    }

    private Cars createCars() {
        consoleRacePresenter.carNamePrompt();
        List<Name> carsNames = consoleInput.carsData();
        return createCarUseCase.process(carsNames);
    }

    private TryCount createTryCount() {
        consoleRacePresenter.tryCountPrompt();
        return consoleInput.tryCountData();
    }
}

