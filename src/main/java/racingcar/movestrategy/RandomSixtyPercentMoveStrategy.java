package racingcar.movestrategy;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomSixtyPercentMoveStrategy implements MoveStrategy{
    @Override
    public boolean isMovable() {
        int randomValue = Randoms.pickNumberInRange(0, 9);
        return randomValue >= 4;
    }
}
