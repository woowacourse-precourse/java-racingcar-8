package racingcar.policy.fake;

import racingcar.policy.NumberGenerator;

public class FixNumberGenerator implements NumberGenerator {

    private final int value;

    public FixNumberGenerator(int value) {
        this.value = value;
    }

    @Override
    public int next() {
        return value;
    }
}
