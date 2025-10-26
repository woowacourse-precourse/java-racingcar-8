package racingcar.domain;

public class Race {

    private static final int MINIMUM_RACE_ROUND = 1;
    private static final int MAXIMUM_RACE_ROUND = 1_000;

    private final Participants participants;
    private final int maxRound;
    private final RaceRecorder raceRecorder;

    public Race(Participants participants, int maxRound) {
        validateMaxRound(maxRound);
        this.participants = participants;
        this.maxRound = maxRound;
        this.raceRecorder = new RaceRecorder();
    }

    private void validateMaxRound(int maxRound) {
        if (maxRound < MINIMUM_RACE_ROUND || maxRound > MAXIMUM_RACE_ROUND) {
            throw new IllegalArgumentException();
        }
    }

    public void start() {
        for (int round = 0; round < maxRound; round++) {
            participants.tryToMoveForEach();
            recordResult(participants);
        }
    }

    private void recordResult(Participants participants) {
        raceRecorder.record(participants.toString());
    }

    public Winners winners() {
        return new Winners(participants.frontRunners());
    }

    public RaceRecorder getRecorder() {
        return this.raceRecorder;
    }
}
