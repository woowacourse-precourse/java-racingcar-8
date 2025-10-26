package racingcar.Model;

public class Car {
    private final String name;
    private int position;
    private static final int MOVE_THRESHOLD = 4;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public String getName() {
        return name;
    }

    public int getCurrentPosition() {
        return position;
    }
}
