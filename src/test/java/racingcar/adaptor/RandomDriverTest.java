package racingcar.adaptor;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.Test;
import racingcar.hexagon.domain.Vehicle;

public class RandomDriverTest {
    private final RandomDriver randomDriver = new RandomDriver();

    @Test
    void 확률_5할_검증() {
        final long drivenCount = 1_000_000;
        final AtomicLong moveCount = new AtomicLong(0);
        final AtomicLong stopCount = new AtomicLong(0);

        double tolerance = 1.0;

        Vehicle vehicle = new Vehicle() {
            @Override
            public void move() {
                moveCount.incrementAndGet();
            }

            @Override
            public void stop() {
                stopCount.incrementAndGet();
            }
        };

        for (long i = 0; i < drivenCount; i++) {
            randomDriver.drive(vehicle);
        }

        long error = Math.abs(moveCount.get() - stopCount.get());
        double rate = (double) error / drivenCount * 100;

        assertThat(rate).isLessThan(tolerance);
    }

}
