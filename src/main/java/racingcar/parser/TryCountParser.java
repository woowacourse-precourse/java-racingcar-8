package racingcar.parser;

public class TryCountParser {

    private TryCountParser() {}

    public static int parse(String tryCountText) {
        try {
            return Integer.parseInt(tryCountText);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수로 숫자가 아닌 값이 입력되었습니다.", e);
        }

    }
}
