package racingcar.domain;

public class Car {
    private final String name;
    private int position = 0;
    private static final int MOVE_THRESHOLD = 4;

    public Car(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
        this.name = name;
    }

    public void move(int value) {
        if (value >= MOVE_THRESHOLD) position++;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
