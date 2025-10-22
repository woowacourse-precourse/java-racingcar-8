package racingcar.server.domain;

public class Position {
    private int value;
    public Position() {
        this(0);
    }
    public Position(int position) {
        this.value = position;
    }
    int getValue() {
        return value;
    }
    void setValue(int value) {
        this.value = value;
    }
}
