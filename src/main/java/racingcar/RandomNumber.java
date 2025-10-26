package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumber {
    public int randomNumberGenerator() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
