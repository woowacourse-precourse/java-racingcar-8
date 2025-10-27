package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberGenerator implements RandomNumber {

    @Override
    public boolean canMove() {
        int number = Randoms.pickNumberInRange(0, 9);
        return number >= 4;
    }

}
