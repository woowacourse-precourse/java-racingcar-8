package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberMaker {

    public int generate() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
