package racingcar.util;

public final class StringToIntegerParser {
    private StringToIntegerParser() {
    }

    public static int parseInt(final String value) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력가능합니다");
        }
    }
}
