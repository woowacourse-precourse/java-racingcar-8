package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Random;

public class Car {
    private static final Integer INITIAL_CAR_SCORE = 0;

    private final String carName;
    private int score;

    private Car(String carName) {
        this.carName = carName;
        this.score = INITIAL_CAR_SCORE;
    }

    public static Car create(String carName) {
        return new Car(carName);
    }

    public void move() {
        MoveCondition condition = MoveCondition.create();
        if(condition.canMove()){
            score++;
        }
    }
}
