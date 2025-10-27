package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private final String name;
    private int position = 0;

    private static final int MOVE_FORWARD_CONDITION = 4;
    private static final int RANDOM_MIN_NUMBER = 0;
    private static final int RANDOM_MAX_NUMBER = 9;

    public Car(String name) {
        this.name = name;
    }

    public void move() {
        int randomNumber = Randoms.pickNumberInRange(RANDOM_MIN_NUMBER, RANDOM_MAX_NUMBER);
        if (randomNumber >= MOVE_FORWARD_CONDITION) {
            this.position++;
        }
    }

    // Getter 함수
    public String getName(){
        return name;
    }

    public int getPosition(){
        return position;
    }
}