package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumber implements NumberGenerator {

    public int pickNumber() {
        return Randoms.pickNumberInRange(0, 9);
    }
}