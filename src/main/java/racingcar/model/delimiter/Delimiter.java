package racingcar.model.delimiter;

public enum Delimiter {
    COMMA(
            "쉼표",
            ","
    ),
    COMMA_SPACE(
            "공백 쉼표",
            ", "
    );

    private final String name;
    private final String value;

    Delimiter(
            String name,
            String value
    ) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }
}
