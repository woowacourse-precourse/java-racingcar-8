package racingcar.utils;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomGenerator {
    private RandomGenerator() {
    }

    /**
     * 0~9 사이 랜덤 정수 반환
     */
    public static int generate() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
