package racingcar.util;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomUtil {
    private RandomUtil() {}

    public static int nextInt() {
        return Randoms.pickNumberInRange(0, 9); // 내부적으로 missionutils 호출
    }
}
