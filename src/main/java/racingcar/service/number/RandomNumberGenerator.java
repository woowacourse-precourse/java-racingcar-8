package racingcar.service.number;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberGenerator implements NumberGenerator {
    @Override
    public int nextNum() {
        return Randoms.pickNumberInRange(0, 9);
    }
}