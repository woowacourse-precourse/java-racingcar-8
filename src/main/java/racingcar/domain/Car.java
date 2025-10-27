package racingcar.domain;

public class Car {

    private final String name;
    private int position;

    public Car(final String name) {
        this.name = name;
        this.position = 0;
    }

    public String name() {
        return name;
    }

    public int position() {
        return position;
    }

    public void move() {
        throw new UnsupportedOperationException("아직 구현안함");
    }
}
