package racingcar.domain;

import static racingcar.constant.ErrorMessage.INVALID_ROUND_COUNT_FORMAT;
import static racingcar.constant.ErrorMessage.INVALID_ROUND_COUNT_RANGE;

import java.math.BigInteger;

public class RoundCount {

    private final BigInteger value;

    public RoundCount(String input) {
        this.value = parseAndValidate(input);
    }

    public static RoundCount from(String input) {
        return new RoundCount(input);
    }

    private BigInteger parseAndValidate(String input) {
        try {
            BigInteger number = new BigInteger(input.strip());
            if (number.compareTo(BigInteger.ONE) < 0) {
                throw new IllegalArgumentException(INVALID_ROUND_COUNT_RANGE.getMessage());
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_ROUND_COUNT_FORMAT.getMessage());
        }
    }
}
