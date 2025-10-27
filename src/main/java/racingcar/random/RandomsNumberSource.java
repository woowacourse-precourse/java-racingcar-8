package racingcar.random;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.NumberSource;

public class RandomsNumberSource implements NumberSource {
    private final int min;
    private final int max;

    public RandomsNumberSource(int min, int max) {
        this.min = min;
        this.max = max;
    }

    @Override
    public int generate() {
        return Randoms.pickNumberInRange(min, max);
    }
}