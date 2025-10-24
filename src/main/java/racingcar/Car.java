package racingcar;

public class Car {
    private static final int MAX_NAME_LENGTH = 5;
    private static final int MIN_NAME_LENGTH = 1;

    private final String name;
    private final MoveStrategy moveStrategy;
    private final int position;

    public Car(String name, MoveStrategy moveStrategy) {
        this(name, moveStrategy, 0);
    }

    private Car(String name, MoveStrategy moveStrategy, int position) {
        validateName(name);
        this.name = name;
        this.moveStrategy = moveStrategy;
        this.position = position;
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }

        String trimmedName = name.trim();
        if (trimmedName.length() < MIN_NAME_LENGTH || trimmedName.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하여야 합니다.");
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public Car move() {
        return new Car(name, moveStrategy, position + 1);
    }

    public Car tryMove() {
        if (moveStrategy.shouldMove()) {
            return move();
        }
        return this;
    }
}
