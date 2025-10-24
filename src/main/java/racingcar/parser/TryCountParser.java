package racingcar.parser;

public class TryCountParser {

    private TryCountParser() {}

    public static int parse(String tryCountText) {
        try {
            int tryCount = Integer.parseInt(tryCountText);
            if (tryCount < 0) throw new IllegalArgumentException("0 이상의 시도 횟수를 입력해 주세요.");
            return tryCount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수로 숫자가 아닌 값이 입력되었습니다.", e);
        }

    }
}
