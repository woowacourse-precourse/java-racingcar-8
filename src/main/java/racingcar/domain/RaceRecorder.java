package racingcar.domain;

public class RaceRecorder {

    private final StringBuilder recorder = new StringBuilder();

    public RaceRecorder() {
    }

    public void record(String result) {
        recorder.append(result);
    }

    public String print() {
        return recorder.toString();
    }
}
