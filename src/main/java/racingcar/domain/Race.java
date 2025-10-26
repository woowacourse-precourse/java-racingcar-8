package racingcar.domain;

public class Race {

    private static final int ZERO = 0;
    private static final int MINIMUM_RACE_ROUND = 1;

    private final Participants participants;
    private final int maxRound;
    private final RaceRecorder raceRecorder;

    public Race(Participants participants, int maxRound) {
        validateRound(maxRound);
        this.participants = participants;
        this.maxRound = maxRound;
        this.raceRecorder = new RaceRecorder();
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

    private void recordResult(Participants participants) {
        raceRecorder.record(participants.toString());
    }

    public Winners winners() {
        return new Winners(participants.frontRunner());
    }

    public RaceRecorder getRecorder() {
        return this.raceRecorder;
    }
}
