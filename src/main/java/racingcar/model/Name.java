package racingcar.model;

public class Name {

    private static final String NAME_EMPTY_ERROR_MESSAGE = "입력값이 null 이거나 비어있을 수 없습니다.";

    private final String value;

    public Name(String value) {
        validateEmpty(value);
        String trimValue = value.trim();
        this.value = trimValue;
    }

    public String getValue() {
        return value;
    }

    private void validateEmpty(String value) {
        if (isEmpty(value)) {
            throw new IllegalArgumentException(NAME_EMPTY_ERROR_MESSAGE);
        }
    }

    private boolean isEmpty(String value) {
        return value == null || value.isBlank();
    }
}
