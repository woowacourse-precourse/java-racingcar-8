package domain;

import camp.nextstep.edu.missionutils.Randoms;

public class FixedNumberMaker implements NumberMaker {
    private final int TEST_NUMBER = 5;

    @Override
    public int getNumber() {
        return Randoms.pickNumberInRange(TEST_NUMBER, TEST_NUMBER);
    }
}
