package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Random {

    public static int getRandomNumber(int min, int max) {
        return Randoms.pickNumberInRange(min, max);
    }
}
