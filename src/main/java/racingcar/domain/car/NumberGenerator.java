package racingcar.domain.car;

import camp.nextstep.edu.missionutils.Randoms;

public class NumberGenerator {

    public int generateNumber() {
        return Randoms.pickNumberInRange(0, 9);
    }

}
