package racingcar.domain;

public class Car implements Comparable<Car> {
    private static final int MIN_NAME_LENGTH = 1;
    private static final int MAX_NAME_LENGTH = 5;
    private static final int MOVE_THRESHOLD = 4;
    private static final int INITIAL_POSITION = 0;
    private static final String POSITION_SYMBOL = "-";

    private final String name;
    private int position;

    public Car(String name) {
        validateName(name);
        this.name = name;
        this.position = INITIAL_POSITION;
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    String.format("자동차 이름은 %d자 이상 %d자 이하만 가능합니다.", MIN_NAME_LENGTH, MAX_NAME_LENGTH));
        }

        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(String.format("자동차 이름은 %d자 이하만 가능합니다.", MAX_NAME_LENGTH));
        }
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

    public String getDisplayPosition() {
        return POSITION_SYMBOL.repeat(position);
    }

    @Override
    public int compareTo(Car other) {
        return Integer.compare(this.position, other.position);
    }
}