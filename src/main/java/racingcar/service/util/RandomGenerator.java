package racingcar.service.util;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.common.RacingCarConstants;

public class RandomGenerator {
    public static int generate() {
        return Randoms.pickNumberInRange(RacingCarConstants.RANDOM_MIN_RANGE, RacingCarConstants.RANDOM_MAX_RANGE);
    }
}