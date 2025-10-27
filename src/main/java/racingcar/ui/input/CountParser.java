package racingcar.ui.input;

public class CountParser {
    public static int parseIntStrict(String raw) {
        try {
            return Integer.parseInt(raw.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException("count is not an integer");
        }
    }
}