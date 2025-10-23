package racingcar.validator;

public class RoundCountValidator {

    private final static String NOT_POSITIVE_INTEGER_MESSAGE = "입력이 양의 정수가 아닙니다.";

    public static void validatePositiveInteger(String input) {
        try {
            int number = Integer.parseInt(input.trim());
            if (number <= 0) {
                throw new IllegalArgumentException(NOT_POSITIVE_INTEGER_MESSAGE);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NOT_POSITIVE_INTEGER_MESSAGE);
        }
    }
}
