package racingcar.interfaces.adapter.inbound.controller;

import racingcar.application.port.inbound.StartRaceUseCase;
import racingcar.application.port.outbound.RaceOutput;
import racingcar.domain.car.Name;
import racingcar.interfaces.adapter.inbound.input.RaceConsoleInput;
import racingcar.domain.race.RaceResult;
import racingcar.domain.race.RaceExecutor;

import java.util.List;


public class RacingCarController {
    private final RaceConsoleInput consoleInput;
    private final StartRaceUseCase startRaceUseCase;
    private final RaceOutput raceOutput;

    public RacingCarController(RaceConsoleInput consoleInput, StartRaceUseCase startRaceUseCase, RaceOutput raceOutput) {
        this.consoleInput = consoleInput;
        this.startRaceUseCase = startRaceUseCase;
        this.raceOutput = raceOutput;
    }

    public void run() {
        List<Name> names = createNames();
        RaceExecutor raceExecutor = createRaceExecutor();
        RaceResult raceResult = startRaceUseCase.start(names, raceExecutor);
        raceOutput.racingResult(raceResult);
    }

    private List<Name> createNames() {
        raceOutput.carNamePrompt();
        return consoleInput.carsData();
    }

    private RaceExecutor createRaceExecutor() {
        raceOutput.raceExecutorPrompt();
        return consoleInput.raceExecutorData();
    }
}

