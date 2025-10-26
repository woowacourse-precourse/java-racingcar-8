package racingcar.model;

public class Car {
    private static final int NAME_MAX_LENGTH = 5;

    private final String name;
    private int distance;

    public Car(String name) {
        validateName(name);
        this.name = name;
        this.distance = 0;
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        if (name.length() > NAME_MAX_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    public void move(boolean canMove) {
        if (canMove) distance++;
    }

    public String getName() {
        return name;
    }

    public int getDistance() {
        return distance;
    }

}
