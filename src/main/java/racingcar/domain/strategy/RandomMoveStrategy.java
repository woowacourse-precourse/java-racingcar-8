package racingcar.domain.strategy;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveStrategy implements MoveStrategy {

    @Override
    public boolean movable() {
        int number = Randoms.pickNumberInRange(0, 9);
        return number >= 4;
    }
}
