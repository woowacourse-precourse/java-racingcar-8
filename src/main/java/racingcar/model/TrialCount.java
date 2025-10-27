package racingcar.model;

import java.text.MessageFormat;
import java.util.regex.Pattern;

public class TrialCount {

    private static final Pattern TRIAL_COUNT_FORMAT = Pattern.compile("\\d+");
    private static final String TRIAL_COUNT_EMPTY_ERROR_MESSAGE = "입력값이 null 이거나 비어있을 수 없습니다.";
    private static final String TRIAL_COUNT_FORMAT_ERROR_MESSAGE = "시도 횟수는 0 이상의 정수만 가능합니다. 현재 입력: {0}";

    private final int value;

    public TrialCount(String value) {
        validate(value);
        this.value = Integer.parseInt(value);
    }

    public int getValue() {
        return value;
    }

    private void validate(String value) {
        validateEmpty(value);
        validateNumeric(value);
        validateNonNegative(value);
    }

    private void validateEmpty(String value) {
        if (isEmpty(value)) {
            throw new IllegalArgumentException(TRIAL_COUNT_EMPTY_ERROR_MESSAGE);
        }
    }

    private boolean isEmpty(String value) {
        return value == null || value.isBlank();
    }

    private void validateNumeric(String value) {
        if (!isNumeric(value)) {
            throw new IllegalArgumentException(MessageFormat.format(TRIAL_COUNT_FORMAT_ERROR_MESSAGE, value));
        }
    }

    private boolean isNumeric(String value) {
        return TRIAL_COUNT_FORMAT.matcher(value).matches();
    }

    private void validateNonNegative(String value) {
        if (!isPositive(value)) {
            throw new IllegalArgumentException(MessageFormat.format(TRIAL_COUNT_FORMAT_ERROR_MESSAGE, value));
        }
    }

    private boolean isPositive(String value) {
        return Integer.parseInt(value) > 0;
    }
}
