package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberGenerator implements NumberGenerator {
    @Override
    public int next() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
