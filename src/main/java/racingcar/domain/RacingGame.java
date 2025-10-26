package racingcar.domain;

import java.util.List;
import racingcar.domain.dto.RoundResult;

public class RacingGame {

    private final RacingCars racingCars;
    private final Round round;

    public RacingGame(RacingCars racingCars, Round round) {
        this.racingCars = racingCars;
        this.round = round;
    }

    public boolean hasNextRound() {
        return round.hasNext();
    }

    public RoundResult playNextRound() {
        racingCars.moveAll();
        round.next();
        return RoundResult.from(racingCars);
    }

    public List<String> findWinners() {
        return racingCars.findWinners();
    }
}
