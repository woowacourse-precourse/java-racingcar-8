package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Objects;
import java.util.Random;
import racingcar.dto.RoundResponse;

public class Car {
    private static final Integer INITIAL_CAR_SCORE = 0;

    private final Name carName;
    private Integer score;

    private Car(String carName) {
        this.carName = Name.create(carName);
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

    public RoundResponse generateResponse() {
        return new RoundResponse(getCarName(),score);
    }

    public Integer getScore() {
        return score;
    }

    public String getCarName() {
        return carName.getCarName();
    }

    public boolean isSameScore(Integer score) {
        return Objects.equals(score, this.score);
    }
}
