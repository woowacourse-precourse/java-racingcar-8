package racingcar.util;

public final class IntParser {

    // 인스턴스화 방지
    private IntParser() {
    }

    public static int parse(String string) {
        try {
            return Integer.parseInt(string);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }
}
