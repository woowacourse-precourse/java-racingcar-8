package racingcar.domain;

public class Race {

    private static final int ZERO = 0;
    private static final int MINIMUM_RACE_ROUND = 1;

    private final Cars participants;
    private final int maxRound;
    private final StringBuilder recorder = new StringBuilder();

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
        for (int round = ZERO; round < maxRound; round++) {
            participants.tryToMoveForEach();
            recordResult(participants);
        }
    }

    private void recordResult(Cars participants) {
        recorder.append(participants.toString());
    }

    public StringBuilder getResult() {
        return this.recorder;
    }
}
