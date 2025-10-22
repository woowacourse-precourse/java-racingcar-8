package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {

    private static final int MIN_NAME_LENGTH = 1;
    private static final int MAX_NAME_LENGTH = 5;
    private static final int MIN_RANDOM = 0;
    private static final int MAX_RANDOM = 9;
    public static final int MOVE_THRESHOLD = 4;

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
        if (randomNumber < MIN_RANDOM || randomNumber > MAX_RANDOM) {
            throw new IllegalArgumentException("난수는 " + MIN_RANDOM + " 이상 " + MAX_RANDOM + " 이하여야 합니다.");
        }
        if (randomNumber >= MOVE_THRESHOLD) {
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
        if (name == null || name.trim().isEmpty() || name.trim().length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("이름은 공백인 아닌 " + MIN_NAME_LENGTH + "~" + MAX_NAME_LENGTH +"자의 문자열입니다.");
        }
    }

    private void moveForward() {
        this.distance += 1;
    }

}
