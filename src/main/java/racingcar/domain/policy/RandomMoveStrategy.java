package racingcar.domain.policy;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.entity.Car;

public class RandomMoveStrategy implements MoveStrategy {

    private final int threshold;

    public RandomMoveStrategy() {
        this.threshold = 4;
    }

    @Override
    public boolean canMove(Car car) {
        int number = Randoms.pickNumberInRange(0, 9);
        return number >= threshold;
    }
}
