package racingcar.domain;

public class Race {

    private static final int MINIMUM_RACE_ROUND = 1;

    private final Cars participants;
    private final int round;

    public Race(Cars participants, int round) {
        validateRound(round);
        this.participants = participants;
        this.round = round;
    }

    private void validateRound(int round) {
        if (round < MINIMUM_RACE_ROUND) {
            throw new IllegalArgumentException();
        }
    }

    public void start() {

    }
}
