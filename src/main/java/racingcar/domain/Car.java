package racingcar.domain;

public class Car {
    private static final int MIN_ROLL_TO_MOVE = 4;
    private static final int MOVE_VALUE = 1;
    private static final int MAX_NAME_LENGTH = 5;
    private final String name;
    private long location;

    public Car(String name) {
        validate(name);
        this.name = name;
        this.location = 0;
    }

    private void validate(String name) {
        validateBlank(name);
        validateNameLength(name);
    }


    private void validateBlank(String name) {
        if (name.isBlank()) {
            String message = "자동차 이름은 공백으로 이루어질 수 없습니다.";
            throw new IllegalArgumentException(message);
        }
    }

    private void validateNameLength(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            String message = "자동차 이름은 최대 5자까지 가능합니다.";
            throw new IllegalArgumentException(message);
        }
    }

    public String getName() {
        return name;
    }

    public long getLocation() {
        return location;
    }

    public void moveByRoll(int rollResult) {
        if (MIN_ROLL_TO_MOVE <= rollResult) {
            this.location += MOVE_VALUE;
        }
    }
}
