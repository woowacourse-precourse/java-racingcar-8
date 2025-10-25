package racingcar;

import racingcar.strategy.MoveNumberGenerator;

public class FixedGenerator implements MoveNumberGenerator {

    private final int fixedNumber;

    public FixedGenerator(int fixedNumber) {
        this.fixedNumber = fixedNumber;
    }

    @Override
    public int generate() {
        return fixedNumber;
    }
}
