package racingcar.application.port.outbound;

import racingcar.domain.race.RaceResult;

public interface RaceOutput {
    void carNamePrompt();
    void raceExecutorPrompt();
    void racingResult(RaceResult raceResult);
}
