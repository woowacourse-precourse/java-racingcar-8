package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private static final int NAME_MAX_LENGTH = 5;
    private static final int MIN_MOVE_CONDITION = 4;

    private final String name;
    private int position = 0;

    public Car(String name) {
        validateName(name);
        this.name = name;
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty() || name.trim().length() > NAME_MAX_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하여야 합니다.");
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void tryMove() {
        if (Randoms.pickNumberInRange(0, 9) >= MIN_MOVE_CONDITION) {
            moveForward();
        }
    }

    public void moveForward() {
        position++;
    }

    public String getCurrentPosition() {
        return  "-".repeat(position);
    }

}
