package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.Constant;

public class RandomMovementStrategy implements MovementStrategy {

    @Override
    public boolean isMovable() {
        int randomNumber = Randoms.pickNumberInRange(
                Constant.MIN_RANDOM_NUMBER,
                Constant.MAX_RANDOM_NUMBER
        );
        return randomNumber >= Constant.MOVE_THRESHOLD;
    }
}