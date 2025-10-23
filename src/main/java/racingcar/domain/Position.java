package racingcar.domain;

public class Position {
    private static final int DEFAULT_POTION = 0;
    private static final int FORWARD_COUNT = 1;

    private final int count;

    public Position() {
        this.count = DEFAULT_POTION;
    }

    public Position(int count) {
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public Position moveForward() {
        return new Position(this.count + FORWARD_COUNT);
    }
}
