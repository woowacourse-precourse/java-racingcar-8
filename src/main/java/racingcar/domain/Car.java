package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {

    private static final int FORWARD_THRESHOLD = 4;
    private static final int MIN_RANDOM_VALUE = 0;
    private static final int MAX_RANDOM_VALUE = 9;
    private static final int INITIAL_POSITION = 0;

    private final String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = INITIAL_POSITION;
    }

    public void move() {
        int randomValue = generateRandomValue();
        if (canMove(randomValue)) {
            position++;
        }
    }

    private int generateRandomValue() {
        return Randoms.pickNumberInRange(MIN_RANDOM_VALUE, MAX_RANDOM_VALUE);
    }

    private boolean canMove(int randomValue) {
        return randomValue >= FORWARD_THRESHOLD;
    }

    public String getName(){
        return name;
    }

    public int getPosition(){
        return position;
    }
}
