package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberService {
    public boolean randomNumber() {
        int randNum = Randoms.pickNumberInRange(0, 9);
        return randNum >= 4;
    }
}
