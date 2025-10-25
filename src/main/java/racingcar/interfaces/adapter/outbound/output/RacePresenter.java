package racingcar.interfaces.adapter.outbound.output;

import racingcar.domain.race.RaceResult;

public interface RacePresenter {
    void carNamePrompt();

    void tryCountPrompt();

    void racingResult(RaceResult raceResult);
}
