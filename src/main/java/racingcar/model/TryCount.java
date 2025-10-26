package racingcar.model;

public class TryCount {
    private final int count;

    public TryCount(String input) {
        this.count = Integer.parseInt(input);
    }

    public int getCount() {
        return count;
    }
}
