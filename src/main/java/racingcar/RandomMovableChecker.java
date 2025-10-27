package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMovableChecker implements MovableChecker {

    @Override
    public boolean isMovable() {
        int randomValue = Randoms.pickNumberInRange(0, 9);
        return randomValue >= 4;
    }
}
