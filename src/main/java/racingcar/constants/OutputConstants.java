package racingcar.constants;

public enum OutputConstants {
    POSITION_MARK("-"),
    CAR_STATUS_SEPARATOR(" : "),
    WINNER_SEPARATOR(", ");

    private final String value;

    OutputConstants(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
