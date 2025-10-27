package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class MoveCondition {
    private static final int MIN_CAN_MOVEMENT_NUMBER = 4;
    private static final int MIN_RANDOM_RANGE = 0;
    private static final int MAX_RANDOM_RANGE = 9;

    Integer condition;

    private MoveCondition() {
        this.condition = generateRandomNumberInRange();
    }


    public static MoveCondition create() {
        return new MoveCondition();
    }


    private Integer generateRandomNumberInRange() {
        return Randoms.pickNumberInRange(MIN_RANDOM_RANGE, MAX_RANDOM_RANGE);
    }


    public boolean canMove() {
        return condition >= MIN_CAN_MOVEMENT_NUMBER;
    }
}
