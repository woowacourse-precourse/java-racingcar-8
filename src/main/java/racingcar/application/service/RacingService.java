package racingcar.application.service;

import racingcar.application.port.inbound.RacingUseCase;
import racingcar.application.port.outbound.MoveGenerator;
import racingcar.domain.car.*;
import racingcar.domain.race.RaceResult;
import racingcar.domain.race.TryCount;
import racingcar.domain.race.service.RacingProcess;

public class RacingService implements RacingUseCase {
    private final MoveGenerator moveGenerator;
    private final MovePolicy movePolicy;
    private final RacingProcess racingProcess;

    public RacingService(MoveGenerator moveGenerator, MovePolicy movePolicy, RacingProcess racingProcess) {
        this.moveGenerator = moveGenerator;
        this.movePolicy = movePolicy;
        this.racingProcess = racingProcess;
    }

    @Override
    public RaceResult process(Cars cars, TryCount tryCount) {
        return racingProcess.process(cars, tryCount.getCount(), movePolicy, moveGenerator::generate);
    }
}
