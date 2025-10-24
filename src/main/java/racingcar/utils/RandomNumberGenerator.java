package racingcar.utils;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.config.GameConfig;

public class RandomNumberGenerator {

    private RandomNumberGenerator() {}

    public static int generate() {
        return Randoms.pickNumberInRange(
                GameConfig.RANDOM_MIN_VALUE.getValue(),
                GameConfig.RANDOM_MAX_VALUE.getValue()
        );
    }
}
