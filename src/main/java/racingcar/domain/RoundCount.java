package racingcar.domain;

import static racingcar.constant.ErrorMessage.INVALID_ROUND_COUNT_FORMAT;
import static racingcar.constant.ErrorMessage.INVALID_ROUND_COUNT_RANGE;

import java.math.BigInteger;
import java.util.function.IntConsumer;

public class RoundCount {

    private final BigInteger value;

    public RoundCount(String input) {
        this.value = parseAndValidate(input);
    }

    public static RoundCount from(String input) {
        return new RoundCount(input);
    }

    public void forEachRound(IntConsumer action) {
        for (BigInteger i = BigInteger.ZERO; i.compareTo(value) < 0; i = i.add(BigInteger.ONE)) {
            action.accept(i.intValue());
        }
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
