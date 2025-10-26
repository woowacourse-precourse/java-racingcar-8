package racingcar.domain;

public class Car {

    private static final Integer CAR_NAME_MAX_LENGTH = 5;
    private static final int MIN_MOVE_THRESHOLD = 4;

    private final String name;
    private Integer position = 0;

    public Car(String name) {
        validateCarNameLength(name);
        this.name = name;
    }

    private Car(String name, Integer position) {
        this.name = name;
        this.position = position;
    }

    public Car copy() {
        return new Car(this.name, this.position);
    }

    public void tryToMove(int number) {
        if (this.canMove(number)) {
            this.move();
        }
    }

    public Integer getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }

    private void move() {
        position++;
    }

    private boolean canMove(int number) {
        return number >= MIN_MOVE_THRESHOLD;
    }

    private void validateCarNameLength(String name) {
        if (name.length() > CAR_NAME_MAX_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다: " + name);
        }
    }

    @Override
    public String toString() {
        return name + " : " + "-".repeat(Math.max(0, position));
    }

}
