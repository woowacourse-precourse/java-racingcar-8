package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;

public class MoveStrategy {

    private final int LEAST_NUMBER = 0;
    private final int MAX_NUMBER = 9;
    private final int LEAST_MOVE_NUMBER = 4;

    public boolean canMove() {
        int randomValue = Randoms.pickNumberInRange(LEAST_NUMBER, MAX_NUMBER);
        return randomValue >= LEAST_MOVE_NUMBER;
    }

}
