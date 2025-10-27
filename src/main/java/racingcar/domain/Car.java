package racingcar.domain;

public class Car {

    private final String name;
    private int position = 0;
    private static final String HYPHEN = "-";
    private static final String COLON = " : ";

    public Car(String name) {
        this.name = name;
    }

    public void moveIfPossible(int randomNumber) {
        if (randomNumber >= 4) {
            position++;
        }
    }

    public boolean isFurtherThan(Car other) {
        return this.position > other.position;
    }

    public boolean isSamePosition(Car other) {
        return this.position == other.position;
    }

    public String currentStatus() {
        return name + COLON + HYPHEN.repeat(position);
    }

    public String displayName() {
        return name;
    }

    public String getName() { // 테스트에서만 사용
        return name;
    }

    public int getPosition() { // 테스트에서만 사용
        return position;
    }
}
