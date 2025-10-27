package racingcar.domain;

/**
 * 경주에 참여하는 자동차를 나타내는 클래스.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.27
 */
public class Car {
    private static final int MOVE_THRESHOLD = 4;

    private final String name;
    private int position = 0;

    public Car(String name) {
        this.name = name;
    }

    public void move(int randomNumber) {
        if (randomNumber >= MOVE_THRESHOLD) {
            position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
