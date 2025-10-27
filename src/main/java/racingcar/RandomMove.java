package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMove implements Move {
    @Override
    public boolean canMove() {
        int num = Randoms.pickNumberInRange(0, 9);
        return num >= 4;
    }
}

