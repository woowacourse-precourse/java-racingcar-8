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
            case ";" -> "세미콜론(;)";
            case " " -> "공백( )";
            case "|" -> "파이프(|)";
            default -> "커스텀 구분자(\"" + value + "\")";
        };
    }

    public static Delimiter comma() {
        return Delimiter.of(",");
    }

    public static Delimiter colon() {
        return Delimiter.of(":");
    }

    public static Delimiter semicolon() {
        return Delimiter.of(";");
    }

    public static Delimiter space() {
        return Delimiter.of(" ");
    }

    public static Delimiter pipe() {
        return Delimiter.of("|");
    }

}