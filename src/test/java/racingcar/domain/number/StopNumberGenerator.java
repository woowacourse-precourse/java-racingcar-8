package racingcar.domain.number;

import camp.nextstep.edu.missionutils.Randoms;

public class StopNumberGenerator implements NumberGenerator {

    @Override
    public int generateNumber() {
        return Randoms.pickNumberInRange(0, 3);
    }
}
