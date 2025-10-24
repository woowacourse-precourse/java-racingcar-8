package racingcar.util;

import racingcar.enums.ExceptionMessages;

public class TryCountValidator {
    private static final String TRY_COUNT_NOT_NATURAL_NUMBER = ExceptionMessages.TRY_COUNT_NOT_NATURAL_NUMBER.getMessage();
    private static final String TRY_COUNT_TOO_LARGE = ExceptionMessages.TRY_COUNT_TOO_LARGE.getMessage();
    private static final int MIN_TRY_COUNT = 1;
    private static final String NUMERIC_PATTERN = "\\d+";

    public void validate(String tryCountInput) throws IllegalArgumentException {
        validateFormat(tryCountInput);
        validateRange(tryCountInput);
    }

    private void validateFormat(String input) {
        if(!input.matches(NUMERIC_PATTERN) || input.isEmpty()) {
            throw new IllegalArgumentException(TRY_COUNT_NOT_NATURAL_NUMBER);
        }
    }

    private void validateRange(String input) {
        int tryCount;

        try{
            tryCount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(TRY_COUNT_TOO_LARGE);
        }

        if (tryCount < MIN_TRY_COUNT) {
            throw new IllegalArgumentException(TRY_COUNT_NOT_NATURAL_NUMBER);
        }
    }
}
