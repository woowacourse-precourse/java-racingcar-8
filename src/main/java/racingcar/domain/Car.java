package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        validateName(name);
        this.name = name;
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty() || name.trim().length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    public void move() {
        int num = Randoms.pickNumberInRange(0, 9);
        if (canMove(num)) {
            position++;
        }
    }

    private boolean canMove(int num) {
        return num >= 4;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public String getStatus() {
        return name + " : " + "-".repeat(position);
    }

}
