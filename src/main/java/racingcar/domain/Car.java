package racingcar.domain;

public class Car {

    private final String name;
    private int position = 0;
    private static final String HYPHEN = "-";
    private static final String COLON = " : ";
    private static final int MAX_CAR_NAME_LENGTH = 5;
    private static final int MIN_CAR_NAME_LENGTH = 1;

    public Car(String name) {
        validateCarNameLength(name);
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

    public void validateCarNameLength(String carName) {
        if (carName.length() >= MAX_CAR_NAME_LENGTH || carName.length() <= MIN_CAR_NAME_LENGTH ) {
            throw new IllegalArgumentException("이름의 길이는 5자를 초과할 수 없습니다.");
        }
    }

    public String getName() { // 테스트에서만 사용
        return name;
    }

    public int getPosition() { // 테스트에서만 사용
        return position;
    }
}
