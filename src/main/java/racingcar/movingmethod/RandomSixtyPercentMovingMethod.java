package racingcar.movingmethod;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomSixtyPercentMovingMethod implements MovingMethod {
    @Override
    public boolean isMovable() {
        int randomValue = Randoms.pickNumberInRange(0, 9);
        return randomValue >= 4;
    }
}
