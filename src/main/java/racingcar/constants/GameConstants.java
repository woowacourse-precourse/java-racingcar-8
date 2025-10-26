package racingcar.constants;

public enum GameConstants {
    MOVING_THRESHOLD(4),
    MIN_RANDOM_VALUE(0),
    MAX_RANDOM_VALUE(9),
    MAX_CAR_NAME_LENGTH(5);

    private final int value;

    GameConstants(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
