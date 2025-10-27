package racingcar.domain;

public class Car {
    private static final String ERROR_NAME_TOO_LONG = "자동차 이름은 5자 이하만 가능합니다.";
    private static final String ERROR_NAME_EMPTY = "자동차 이름은 1자 이상이어야 합니다.";
    private final String name;
    private int distance;

    public String getName() {
        return name;
    }

    public int getDistance() {
        return distance;
    }

    public Car(String carName) {
        String trimmed = carName.trim();
        validateName(trimmed);
        this.name = trimmed;
    }

    private void validateName(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException(ERROR_NAME_TOO_LONG);
        }
        if (name.length() < 1) {
            throw new IllegalArgumentException(ERROR_NAME_EMPTY);
        }
    }

    public void move() {
        this.distance++;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Car)) return false;
        return name.equals(((Car) o).name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
