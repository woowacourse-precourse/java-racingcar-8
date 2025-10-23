package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberGenerator implements NumberGenerator{
    private final int LEAST_NUMBER = 0;
    private final int MAX_NUMBER = 9;

    public int generate() {
        return Randoms.pickNumberInRange(LEAST_NUMBER, MAX_NUMBER);
    }
}
