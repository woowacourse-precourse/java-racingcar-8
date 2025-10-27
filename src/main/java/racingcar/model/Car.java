package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private static final int FORWARD_MINIMUM = 4;
    private static final int MIN_RANDOM = 0;
    private static final int MAX_RANDOM = 9;

    private final String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void move() {
        int randomValue = Randoms.pickNumberInRange(MIN_RANDOM, MAX_RANDOM);

        if (randomValue >= FORWARD_MINIMUM) {
            this.position += 1;
        }
    }
}
