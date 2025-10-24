package racingcar.domain;

public class Race {

    private static final int MINIMUM_RACE_ROUND = 1;

    private final Cars participants;
    private final int maxRound;

    public Race(Cars participants, int maxRound) {
        validateRound(maxRound);
        this.participants = participants;
        this.maxRound = maxRound;
    }

    private void validateRound(int round) {
        if (round < MINIMUM_RACE_ROUND) {
            throw new IllegalArgumentException();
        }
    }

    public void start() {

    }
}
