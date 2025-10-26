package racingcar.parser;

public class AttemptParser {

    private AttemptParser() {
    }

    public static Integer parseAttempt(String input) {
        int attempt = validateAndParseNumeric(input);
        validatePositiveNumber(attempt);

        return attempt;
    }

    private static int validateAndParseNumeric(String input) {
        int attempt;
        try {
            attempt = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자로만 입력해야 합니다.");
        }
        return attempt;
    }

    private static void validatePositiveNumber(int attempt) {
        if (attempt <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 양수여야 합니다.");
        }
    }

}
