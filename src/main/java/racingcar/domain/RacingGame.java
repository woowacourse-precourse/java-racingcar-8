package racingcar.domain;

import java.util.function.IntSupplier;

public final class RacingGame {
    private final IntSupplier rng;
    private final int moveThreshold;

    public RacingGame(IntSupplier rng, int moveThreshold) {
        this.rng = rng;
        this.moveThreshold = moveThreshold;
    }

    public Cars playRound(Cars cars) {
        return cars.moveAll(() -> rng.getAsInt() >= moveThreshold);
    }
}