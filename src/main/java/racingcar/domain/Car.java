package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        validateFormat(name);
        this.name = name;
    }

    public void tryMove() {
        if ( Randoms.pickNumberInRange(0, 9) >= 4) {
            position ++;
        }
    }

    private void validateFormat(String inputText) {
        if (name.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException();
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
