package racingcar.controller;

import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.FixedLengthTrack;
import racingcar.domain.Track;

public class RaceDirector {

    // Private methods
    public RaceResult runRace(List<Car> cars, int attempts, int trackLength) {
        Track track = new FixedLengthTrack(trackLength);
        RacingGame game = new RacingGame(cars, track, attempts);

        game.ready();
        game.play();

        return new RaceResult(game.getHistory(), game.getWinners());
    }
}
