package racingcar.domain;

public class Car {

    private final String name;

    private int position;

    public Car(String name) {
        if (name.length() >= 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
        this.name = name;
        this.position = 1;
    }

    public int getPosition() {
        return position;
    }

    public void drive() {
        this.position += 1;
    }

    @Override
    public String toString() {
        return name + " : " + "-".repeat(position);
    }
}
