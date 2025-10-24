package racingcar.racinggame;

public class RacingRound {

    private static final int MIN_ROUND = 0;

    private long remainingRounds;

    public RacingRound(long remainingRounds) {
        validate(remainingRounds);
        this.remainingRounds = remainingRounds;
    }

    public boolean tryNextRound() {
        if (remainingRounds <= MIN_ROUND) {
            return false;
        }
        this.remainingRounds--;
        return true;
    }

    private void validate(long round) {
        if (round < MIN_ROUND) {
            throw new IllegalArgumentException("round should be greater than " + MIN_ROUND);
        }
    }
}
