package racingcar.util;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveStrategy {
    private static final int MIN = 0;
    private static final int MAX = 9;
    private static final int THRESHOLD = 4;

    public static boolean isMove() {
        Integer randomNumber = generateRandomNumber();
        return randomNumber >= THRESHOLD;
    }

    private static Integer generateRandomNumber() {
        return Randoms.pickNumberInRange(MIN, MAX);
    }

}
