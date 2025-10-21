package racingcar.domain.car;

import java.util.Objects;

public class CarName {

    private static final int MAX_NAME_LENGTH = 5;

    private final String value;

    public CarName(final String value) {
        validateBlank(value);
        validateLength(value);

        this.value = value.trim();
    }

    private void validateBlank(final String value) {
        if (value == null) {
            throw new IllegalArgumentException("자동차 이름이 null 값일 수 없습니다.");
        }
        if (value.isBlank()) {
            throw new IllegalArgumentException("자동차 이름이 빈 값일 수 없습니다.");
        }
    }

    private void validateLength(final String value) {
        if (value.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름 길이가 5보다 길 수 없습니다.");
        }
    }

    public String getValue() {
        return value;
    }

    @Override
    public final boolean equals(final Object o) {
        if (!(o instanceof final CarName name)) {
            return false;
        }

        return Objects.equals(value, name.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
