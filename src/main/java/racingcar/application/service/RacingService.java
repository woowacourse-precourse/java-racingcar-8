package racingcar.application.service;

import racingcar.application.port.inbound.RacingUseCase;
import racingcar.application.port.outbound.MoveGenerator;
import racingcar.domain.car.*;
import racingcar.domain.race.Race;
import racingcar.domain.race.RaceResult;
import racingcar.domain.race.RaceExecutor;

public class RacingService implements RacingUseCase {
    private final MoveGenerator moveGenerator;
    private final MovePolicy movePolicy;

    public RacingService(MoveGenerator moveGenerator, MovePolicy movePolicy) {
        this.moveGenerator = moveGenerator;
        this.movePolicy = movePolicy;
    }

    @Override
    public RaceResult process(Cars cars, RaceExecutor raceExecutor) {
        Race race = new Race(cars, movePolicy, raceExecutor);
        return race.run(moveGenerator::generate);
    }
}
