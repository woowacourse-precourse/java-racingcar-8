package racingcar.constants;

public enum SeparatorConstants {
    CAR_NAME_SEPARATOR(",");

    private final String separator;

    SeparatorConstants(String separator) {
        this.separator = separator;
    }

    public String getSeparator() {
        return separator;
    }
}
