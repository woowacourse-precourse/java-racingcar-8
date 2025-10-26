package domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Random {

    public int getRandomNumber() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
