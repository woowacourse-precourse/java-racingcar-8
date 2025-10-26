package domain;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberMaker implements NumberMaker {
    private static final int MIN_VALUE = 0;
    private static final int RANGE = 9;

    @Override
    public int getNumber() {
        return Randoms.pickNumberInRange(MIN_VALUE, RANGE);
    }
}
