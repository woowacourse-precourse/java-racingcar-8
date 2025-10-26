package racingcar.interfaces.adapter.inbound.controller;

import racingcar.application.port.inbound.RacingUseCase;
import racingcar.application.port.inbound.StartRaceUseCase;
import racingcar.domain.car.Name;
import racingcar.interfaces.adapter.inbound.input.RaceConsoleInput;
import racingcar.domain.race.RaceResult;
import racingcar.domain.race.RaceExecutor;
import racingcar.interfaces.adapter.outbound.output.ConsoleRacePresenter;

import java.util.List;


public class RacingCarController {
    private final RaceConsoleInput consoleInput;
    private final StartRaceUseCase startRaceUseCase;
    private final ConsoleRacePresenter consoleRacePresenter;

    public RacingCarController(RaceConsoleInput consoleInput, StartRaceUseCase startRaceUseCase, ConsoleRacePresenter consoleRacePresenter) {
        this.consoleInput = consoleInput;
        this.startRaceUseCase = startRaceUseCase;
        this.consoleRacePresenter = consoleRacePresenter;
    }

    public void run() {
        List<Name> names = createNames();
        RaceExecutor raceExecutor = createRaceExecutor();
        RaceResult raceResult = startRaceUseCase.start(names, raceExecutor);
        consoleRacePresenter.racingResult(raceResult);
    }

    private List<Name> createNames() {
        consoleRacePresenter.carNamePrompt();
        return consoleInput.carsData();
    }

    private RaceExecutor createRaceExecutor() {
        consoleRacePresenter.raceExecutorPrompt();
        return consoleInput.raceExecutorData();
    }
}

