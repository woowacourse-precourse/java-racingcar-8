package racingcar.domain;

import java.util.Objects;

public final class Car {
    private static final int NAME_MIN = 1;
    private static final int NAME_MAX = 5;

    private final String name;
    private int position;

    public Car(String name) {
        this.name = validateName(name);
        this.position = 0;
    }

    private String validateName(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("자동차 이름은 null일 수 없습니다.");
        }
        String trimmed = raw.trim();
        int len = trimmed.length();
        if (len < NAME_MIN || len > NAME_MAX) {
            throw new IllegalArgumentException("자동차 이름은 1~5자여야 합니다: " + trimmed);
        }
        return trimmed;
    }

    public String name() {
        return name;
    }

    public int position() {
        return position;
    }

    public void moveIf(boolean movable) {
        if (movable) {
            position++;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Car)) return false;
        Car other = (Car) o;
        return Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
