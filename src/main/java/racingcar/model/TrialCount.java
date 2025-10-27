package racingcar.model;

public class TrialCount {

    private static final String TRIAL_COUNT_EMPTY_ERROR_MESSAGE = "입력값이 null 이거나 비어있을 수 없습니다.";

    private final int value;

    public TrialCount(String value) {
        validateEmpty(value);
        this.value = Integer.parseInt(value);
    }

    public int getValue() {
        return value;
    }

    private void validateEmpty(String value) {
        if (isEmpty(value)) {
            throw new IllegalArgumentException(TRIAL_COUNT_EMPTY_ERROR_MESSAGE);
        }
    }

    private boolean isEmpty(String value) {
        return value == null || value.isBlank();
    }
}
