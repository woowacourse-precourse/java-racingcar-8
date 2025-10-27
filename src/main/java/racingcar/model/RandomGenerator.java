package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomGenerator implements NumberGenerator{
    @Override
    public int pick() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
