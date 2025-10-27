package racingcar.model;

import java.math.BigInteger;

public record CarPosition(
        BigInteger position
) {
    private static final BigInteger DEFAULT_POSITION = new BigInteger("0");
    private static final BigInteger MIN_POSITION = new BigInteger("0");

    public CarPosition() {
        this(DEFAULT_POSITION);
    }

    public CarPosition(BigInteger position) {
        if (MIN_POSITION.compareTo(position) > 0) {
            this.position = DEFAULT_POSITION;
            return;
        }
        this.position = position;
    }
}
