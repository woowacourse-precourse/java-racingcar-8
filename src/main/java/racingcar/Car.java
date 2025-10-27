package racingcar;

import java.util.Objects;

public class Car {
    private static final int NAME_MAX_LENGTH = 5;
    private final String name;
    private int position = 0;

    public Car(final String name) {
        validateName(name);
        this.name = name.trim();
    }

    public String name() {
        return name;
    }

    public int position() {
        return position;
    }

    public void moveIfCanAdvance(final int randomNumber) {
        if (randomNumber >= 4) {
            position++;
        }
    }

    private void validateName(final String candidate) {
        validateNotNull(candidate);
        String trimmed = candidate.trim();
        validateNotEmpty(trimmed);
        validateLength(trimmed);
    }

    private void validateNotNull(final String value) {
        if (value == null) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
    }

    private void validateNotEmpty(final String value) {
        if (value.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
    }

    private void validateLength(final String value) {
        int codePointLen = value.codePointCount(0, value.length());
        if (codePointLen > NAME_MAX_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다: " + value);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Car car)) return false;
        return Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}