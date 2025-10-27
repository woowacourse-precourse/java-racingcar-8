package racingcar;

import java.util.Objects;

public final class Car {
    private static final int MIN_NAME_LENGTH = 1;
    private static final int MAX_NAME_LENGTH = 5;

    private final String name;
    private int position = 0;

    public Car(final String name) {
        this.name = validateName(name);
    }

    private String validateName(final String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("[ERROR] 자동차 이름은 null일 수 없습니다.");
        }
        final String trimmed = raw.trim();
        final int len = trimmed.length();
        if (len < MIN_NAME_LENGTH || len > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("[ERROR] 자동차 이름은 1~5자여야 합니다.");
        }
        return trimmed;
    }

    public void moveForward() {
        position++;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Car)) return false;
        Car car = (Car) o;
        return position == car.position && name.equals(car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, position);
    }
}