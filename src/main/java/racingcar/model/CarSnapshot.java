package racingcar.model;

import java.math.BigInteger;

public record CarSnapshot(
        String name,
        BigInteger position
) {
}