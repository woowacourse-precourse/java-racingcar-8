package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private static final int MAX_NAME_LENGTH = 5;
    private static final int DEFAULT_POSITION = 0;

    String name;
    int position;

    public Car(String name) {
        setName(name);
        this.position = DEFAULT_POSITION;
    }

    private void setName(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름이 너무 깁니다.");
        }
        this.name = name;
    }

    public int move() {
        int randomValue = Randoms.pickNumberInRange(0, 9);
        if (randomValue >= 4) {
            position++;
        }

        return position;
    }
}
