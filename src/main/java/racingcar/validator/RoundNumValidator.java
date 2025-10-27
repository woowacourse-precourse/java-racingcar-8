package racingcar.validator;

public class RoundNumValidator {
    public static int validate(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("시도 횟수는 비어있을 수 없습니다.");
        }
        int roundNum = parseToInt(input);
        if (roundNum <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        return roundNum;
    }

    private static int parseToInt(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}
