package racingcar.utils;

public class TryCountValidator {

    public static int validate(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("시도 횟수 입력이 비어 있습니다.");
        }

        int tryCount;
        try {
            tryCount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자만 입력해야 합니다.");
        }

        if (tryCount <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }

        return tryCount;
    }
}
