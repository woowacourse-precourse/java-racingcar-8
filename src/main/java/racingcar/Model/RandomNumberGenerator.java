package racingcar.Model;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberGenerator {
    public int generate(Integer min, Integer max) {
        return Randoms.pickNumberInRange(min, max);
    }
}
