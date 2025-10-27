package racingcar;

public class Car {
    private final String name;
    private int position;

    public Car(String name, int position) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException();
        }

        if (name.length() > 5) {
            throw new IllegalArgumentException();
        }

        if (position < 0) {
            throw new IllegalArgumentException();
        }

        this.name = name;
        this.position = position;
    }

    public Car(String name) {
        this(name, 0);
    }

    public void move(MoveCondition moveCondition) {
        if (moveCondition.canMove()) {
            position++;
        }
    }

    public boolean isMaxPosition(int maxPosition) {
        return position == maxPosition;
    }

    public int getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }
}
