package racingcar.domain;

public class Car {
    private static final int MOVE_CONDITION = 4;

    private final String name;
    private int position;

    public Car(String name) {
        this.name = name.trim();
        this.position = 0;
    }

    public void move(int power) {
        if (power >= MOVE_CONDITION) {
            this.position++;
        }
    }

    public boolean isAt(int position) {
        return this.position == position;
    }

    public int findMaxPosition(int maxPosition) {
        return Math.max(maxPosition, this.position);
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
