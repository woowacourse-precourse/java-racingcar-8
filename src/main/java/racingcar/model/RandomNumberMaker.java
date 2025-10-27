package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberMaker {

    public int getRandomNumber() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
