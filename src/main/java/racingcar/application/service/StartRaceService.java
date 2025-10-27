package racingcar.application.service;

import racingcar.application.port.inbound.CreateCarUseCase;
import racingcar.application.port.inbound.RacingUseCase;
import racingcar.application.port.inbound.StartRaceUseCase;
import racingcar.domain.car.Cars;
import racingcar.domain.car.Name;
import racingcar.domain.race.RaceExecutor;
import racingcar.domain.race.RaceResult;

import java.util.List;

public class StartRaceService implements StartRaceUseCase {
    private final CreateCarUseCase createCarUseCase;
    private final RacingUseCase racingUseCase;

    public StartRaceService(CreateCarUseCase createCarUseCase, RacingUseCase racingUseCase) {
        this.createCarUseCase = createCarUseCase;
        this.racingUseCase = racingUseCase;
    }

    @Override
    public RaceResult start(List<Name> names, RaceExecutor raceExecutor) {
        Cars cars = createCarUseCase.process(names);
        return racingUseCase.process(cars, raceExecutor);
    }
}
