package racingcar.model;

import java.util.Objects;
import racingcar.constants.GameConstants;

public class Car {

    private final String name;
    private int distance;

    private Car(String name) {
        this.name = name;
        this.distance = 0;
    }

    public static Car create(String name) {
        validateName(name);
        return new Car(name);
    }

    public void attemptMove(int randomNumber) {
        if (randomNumber < GameConstants.MIN_RANDOM || randomNumber > GameConstants.MAX_RANDOM) {
            throw new IllegalArgumentException(
                    "난수는 " + GameConstants.MIN_RANDOM + " 이상 " + GameConstants.MAX_RANDOM + " 이하여야 합니다.");
        }
        if (randomNumber >= GameConstants.MOVE_THRESHOLD) {
            moveForward();
        }
    }

    public String getName() {
        return name;
    }

    public int getDistance() {
        return distance;
    }

    private static void validateName(String name) {
        if (name == null || name.trim().isEmpty() || name.trim().length() > GameConstants.MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(
                    "이름은 공백인 아닌 " + GameConstants.MIN_NAME_LENGTH + "~" + GameConstants.MAX_NAME_LENGTH + "자의 문자열입니다.");
        }
    }

    private void moveForward() {
        this.distance += 1;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Car car = (Car) o;
        return Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
