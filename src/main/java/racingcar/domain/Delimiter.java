package racingcar.domain;

public class Delimiter {

    private final String value;

    private Delimiter(String value) {
        this.value = value;
    }

    public static Delimiter of(String value) {
        return new Delimiter(value);
    }

    public String getValue() {
        return value;
    }

    public String getDescription() {
        return switch (value) {
            case "," -> "쉼표(,)";
            case ":" -> "콜론(:)";
            default -> "\"" + value + "\"";
        };
    }

    public static Delimiter comma() {
        return Delimiter.of(",");
    }

    public static Delimiter colon() {
        return Delimiter.of(":");
    }

}