package racingcar.validation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import racingcar.constants.ErrorConstants;
import racingcar.constants.GameConstants;
import racingcar.constants.SeparatorConstants;

public class InputValidator {

    private InputValidator() {
        // 유틸리티 클래스이므로 인스턴스 생성 방지
    }

    public static List<String> validateCarNames(final String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(ErrorConstants.EMPTY_CAR_NAME_ERROR.getErrorMessage());
        }

        final List<String> carNames = Arrays.asList(input.split(SeparatorConstants.CAR_NAME_SEPARATOR.getSeparator()));
        final List<String> trimmedNames = new ArrayList<>();

        for (final String name : carNames) {
            final String trimmedName = name.trim();
            if (trimmedName.isEmpty()) {
                throw new IllegalArgumentException(ErrorConstants.INVALID_CAR_NAME_ERROR.getErrorMessage());
            }
            if (trimmedName.length() > GameConstants.MAX_CAR_NAME_LENGTH.getValue()) {
                throw new IllegalArgumentException(ErrorConstants.CAR_NAME_TOO_LONG_ERROR.getErrorMessage());
            }
            trimmedNames.add(trimmedName);
        }

        return trimmedNames;
    }

    public static int validateAttemptCount(final String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(ErrorConstants.EMPTY_ATTEMPT_COUNT_ERROR.getErrorMessage());
        }

        try {
            final int attemptCount = Integer.parseInt(input.trim());
            if (attemptCount <= 0) {
                throw new IllegalArgumentException(ErrorConstants.INVALID_ATTEMPT_COUNT_ERROR.getErrorMessage());
            }
            return attemptCount;
        } catch (final NumberFormatException e) {
            throw new IllegalArgumentException(ErrorConstants.NON_NUMERIC_ATTEMPT_COUNT_ERROR.getErrorMessage());
        }
    }
}
