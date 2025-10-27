package racingcar.application;

import racingcar.application.required.RaceProgressPort;
import racingcar.application.provided.RaceStarter;
import racingcar.domain.Race;

public class RaceService implements RaceStarter {
    private final RaceProgressPort progressPort;

    public RaceService(RaceProgressPort progressPort) {
        this.progressPort = progressPort;
    }

    public void startRace(Race race) {
        progressPort.onRaceStart();
        while (race.isNotFinished()) {
            race.proceed();
            progressPort.onRaceProgress(race.snapshot());
        }
        progressPort.onRaceFinished(race.snapshot());
    }
}