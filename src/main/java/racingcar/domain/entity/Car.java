package racingcar.domain.entity;

public class Car {

    private static final int MAX_NAME_LENGTH = 5;

    private final String name;
    private int position;

    public Car(String name) {
        validateName(name);
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public int getPosition() {
        return this.position;
    }

    public void moveIf(boolean canMove) {
        if (canMove) {
            this.position++;
        }
    }

    private void validateName(String name) {
        validateNameBlank(name);
        validateNameTooLong(name);
    }

    private void validateNameBlank(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("이름은 최소 1자 이상이어야 합니다.");
        }
    }

    private void validateNameTooLong(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("이름은 최대 5자입니다.");
        }
    }
}
