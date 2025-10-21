package racingcar.domain;

public class Car {

    private final String name;
    private int position;

    public Car(String name) {
        if (name.isEmpty() || name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하이어야 합니다.");
        }
        this.name = name;
        this.position = 0;
    }

    public void move(boolean canMove) {
        if (canMove) {
            position++;
        }
    }

    public String name() {
        return name;
    }

    public int position() {
        return position;
    }

}
