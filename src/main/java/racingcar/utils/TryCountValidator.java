package racingcar.utils;

public class TryCountValidator {

    private static final String ERROR_NOT_EMPTY = "문자열이 비어있거나 공백입니다.";
    private static final String ERROR_NOT_NUMBER = "시도 횟수는 숫자여야 합니다.";
    private static final String ERROR_NOT_POSITIVE = "시도 횟수는 1 이상의 양수여야 합니다.";

    public static int validateAndConvert(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ERROR_NOT_EMPTY);
        }

        try {
            int count = Integer.parseInt(input);
            if (count <= 0) {
                throw new IllegalArgumentException(ERROR_NOT_POSITIVE);
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_NOT_NUMBER + " (입력: " + input + ")");
        }
    }
}
