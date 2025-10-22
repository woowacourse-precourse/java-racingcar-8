package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public final class RandomValueGenerator {

    private RandomValueGenerator() {}

    public static int generate() {
        return Randoms.pickNumberInRange(0, 9);
    }
}