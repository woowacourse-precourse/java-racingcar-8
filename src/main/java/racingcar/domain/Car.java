package racingcar.domain;

import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_EMPTY;
import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_TOO_LONG;

import java.util.Objects;
import racingcar.util.StringUtils;

public class Car implements Comparable<Car> {

    private static final int MAX_NAME_LENGTH = 5;
    private static final int MOVE_THRESHOLD = 4;

    private final String name;
    private int position;

    public static Car of(String name) {
        String trimmedName = name.strip();
        validateName(trimmedName);
        return new Car(trimmedName);
    }

    private Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public void move(int number) {
        if (canMove(number)) {
            position++;
        }
    }

    private static void validateName(String trimmedName) {
        validateNotBlank(trimmedName);
        validateLength(trimmedName);
    }

    private static void validateNotBlank(String name) {
        if (StringUtils.isBlank(name)) {
            throw new IllegalArgumentException(INVALID_CAR_NAME_EMPTY.getMessage());
        }
    }

    private static void validateLength(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(INVALID_CAR_NAME_TOO_LONG.getMessage());
        }
    }

    private boolean canMove(int number) {
        return number >= MOVE_THRESHOLD;
    }

    @Override
    public String toString() {
        return name + " : " + "-".repeat(position);
    }

    @Override
    public int compareTo(Car o) {
        return Integer.compare(o.position, this.position);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Car car = (Car) o;
        return Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
