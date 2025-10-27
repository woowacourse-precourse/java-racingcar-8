package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        validateName(name);
        this.name = name;
    }

    private void validateName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("이름이 비어있습니다.");
        }

        if (name.length() > 5) {
            throw new IllegalArgumentException("이름은 5자 이하여야 합니다.");
        }
    }

    public void move(int randomValue) {
        if (randomValue >= 4) {
            position++;
        }
    }

    public void move() {
        int randomValue = Randoms.pickNumberInRange(0, 9);
        move(randomValue);
    }

    public boolean isAtPosition(int position) {
        return this.position == position;
    }

    public boolean isFurtherThan(int position) {
        return this.position > position;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}