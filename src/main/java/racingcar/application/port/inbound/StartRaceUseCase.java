package racingcar.application.port.inbound;


import racingcar.domain.car.Name;
import racingcar.domain.race.RaceResult;
import racingcar.domain.race.RaceExecutor;

import java.util.List;

public interface StartRaceUseCase {
    RaceResult start(List<Name> names, RaceExecutor raceExecutor);
}
