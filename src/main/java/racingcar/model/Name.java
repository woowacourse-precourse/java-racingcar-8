package racingcar.model;

import java.text.MessageFormat;
import java.util.Objects;
import java.util.regex.Pattern;

public class Name {

    private static final Pattern NAME_FORMAT = Pattern.compile("[a-zA-Z]+");
    private static final int NAME_MAX_LENGTH = 5;
    private static final String NAME_EMPTY_ERROR_MESSAGE = "입력값이 null 이거나 비어있을 수 없습니다.";
    private static final String NAME_FORMAT_ERROR_MESSAGE = "이름은 영문자만 가능합니다. 현재 입력: {0}";
    private static final String NAME_LENGTH_ERROR_MESSAGE = "이름은 최대 " + NAME_MAX_LENGTH + "글자까지 가능합니다. 현재 입력: {0}";

    private final String value;

    public Name(String value) {
        validateEmpty(value);
        String trimValue = value.trim();
        validate(trimValue);
        this.value = trimValue;
    }

    public String getValue() {
        return value;
    }

    private void validate(String value) {
        validateFormat(value);
        validateLength(value);
    }

    private void validateEmpty(String value) {
        if (isEmpty(value)) {
            throw new IllegalArgumentException(NAME_EMPTY_ERROR_MESSAGE);
        }
    }

    private boolean isEmpty(String value) {
        return value == null || value.isBlank();
    }

    private void validateFormat(String value) {
        if (isNotEnglish(value)) {
            throw new IllegalArgumentException(MessageFormat.format(NAME_FORMAT_ERROR_MESSAGE, value));
        }
    }

    private boolean isNotEnglish(String value) {
        return !NAME_FORMAT.matcher(value).matches();
    }

    private void validateLength(String value) {
        if (isOverMaxLength(value)) {
            throw new IllegalArgumentException(MessageFormat.format(NAME_LENGTH_ERROR_MESSAGE, value));
        }
    }

    private boolean isOverMaxLength(String value) {
        return NAME_MAX_LENGTH < value.length();
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final Name name = (Name) o;
        return Objects.equals(getValue(), name.getValue());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getValue());
    }
}
