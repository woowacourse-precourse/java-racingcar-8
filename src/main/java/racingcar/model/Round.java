package racingcar.model;

import racingcar.exception.ApplicationException;
import racingcar.exception.RoundException;

public class Round {

    private static final int MINIMUM_ROUND_NUMBER = 1;

    private final int round;

    private Round(int round) {
        this.round = round;
    }

    public static Round from(int roundNumber) {
        validateRoundNumberIsPositive(roundNumber);
        return new Round(roundNumber);
    }

    private static void validateRoundNumberIsPositive(int round) {
        if (round < MINIMUM_ROUND_NUMBER) {
            throw new ApplicationException(RoundException.INVALID_ROUND_NUMBER, MINIMUM_ROUND_NUMBER);
        }
    }

    public int getRound() {
        return round;
    }
}
