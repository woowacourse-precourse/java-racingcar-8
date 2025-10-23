package racingcar.validator;

public class InputValidator {
    public int validateAndParseRoundCount(String input) {
        try {
            int count = Integer.parseInt(input);
            validatePositive(count);
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

    private void validatePositive(int count) {
        if (count < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
}
