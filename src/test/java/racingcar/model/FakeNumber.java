package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class FakeNumber implements NumberGenerator {
    public FakeNumber() {
    }

    @Override
    public int pickNumber() {
        return Randoms.pickNumberInRange(4, 9);
    }

    public int pickNumberToPause() {
        return Randoms.pickNumberInRange(0, 3);
    }
}
