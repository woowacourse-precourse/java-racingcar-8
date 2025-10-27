package racingcar.util;

public enum Config {

    MAXIMUM_NAME_LENGTH(5),
    MINIMUM_RACE_NUMBER(1),
    CAR_MOVE_CONDITION(4),
    ;

    private final int value;

    Config(int value) {
        this.value = value;
    }

    public int get() {
        return value;
    }
}
