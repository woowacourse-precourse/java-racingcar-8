package racingcar.model;

import java.util.Objects;

public class Car {

    private static final int MAX_NAME_LENGTH = 5;
    private static final String LENGTH_EXCEPTION_MESSAGE = "이름은 5자를 넘을 수 없습니다.";
    private static final String BLANK_EXCEPTION_MESSAGE = "이름은 빈칸일 수 없습니다.";

    private final String name;
    private final int moveCount;

    public Car(String name, int moveCount) {
        this.name = validateName(name);
        this.moveCount = validateMoveCount(moveCount);
    }

    public String getName() {
        return name;
    }

    public int getMoveCount() {
        return moveCount;
    }

    public Car increaseMoveCount() {
        return new Car(name, moveCount + 1);
    }

    private String validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(BLANK_EXCEPTION_MESSAGE);
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(LENGTH_EXCEPTION_MESSAGE);
        }
        return name;
    }

    private int validateMoveCount(int moveCount) {
        if (moveCount < 0) {
            throw new IllegalArgumentException();
        }
        return moveCount;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Car car = (Car) o;
        return moveCount == car.moveCount && Objects.equals(name, car.name);
    }
}
