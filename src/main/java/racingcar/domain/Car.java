package racingcar.domain;

public final class Car {

    private final String name;
    private int position;

    public Car(String name) {
        this.name = name == null ? "" : name.trim();
        this.position = 0;
    }

    public String name() {
        return name;
    }

    public int position() {
        return position;
    }

    public void moveIf(boolean movable) {
        if (movable) {
            this.position++;
        }
    }
}
