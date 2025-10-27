package racingcar.model.dto;

import java.math.BigInteger;

public record CarSnapshot(
        String name,
        BigInteger position
) {
}
