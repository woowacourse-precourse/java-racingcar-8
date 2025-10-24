package racingcar.config;

public enum GameConfig {
    MOVE_CONDITION_THRESHOLD(4),
    MAX_NAME_LENGTH(5),
    RANDOM_MIN_VALUE(0),
    RANDOM_MAX_VALUE(9);

    private final int value;

    GameConfig(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
