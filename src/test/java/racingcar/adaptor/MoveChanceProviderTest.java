package racingcar.adaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static racingcar.hexagon.domain.value.MovableState.*;

import org.junit.jupiter.api.Test;
import racingcar.hexagon.domain.value.MovableState;
import racingcar.hexagon.outbound.Randomizer;

public class MoveChanceProviderTest {
    private final Randomizer<MovableState> randomizer = new MoveChanceProvider();

    @Test
    void 확률_5할_검증() {
        long moveCount = 0L;
        long stopCount = 0L;

        long testSize = 1_000_000;

        double tolerance = 1.0;

        for (long i = 0; i < testSize; i++) {
            if (randomizer.get() == MOVE) {
                moveCount++;
                continue;
            }
            stopCount++;
        }

        double rate = getErrorRate(moveCount, stopCount);

        assertThat(rate).isLessThan(tolerance);
    }

    private double getErrorRate(long a, long b) {
        long total = a + b;
        long absError = Math.abs(a - b);
        return (double) absError / total * 100;
    }

}
