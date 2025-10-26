package racingcar.domain;

public class RaceRecorder {

    private static final String LINE_BREAK = "\n";

    private final StringBuilder recorder = new StringBuilder();

    public RaceRecorder() {
    }

    public void record(String result) {
        recorder.append(result).append(LINE_BREAK);
    }

    @Override
    public String toString() {
        return recorder.toString();
    }
}
