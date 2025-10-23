package racingcar.adaptor;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.Test;
import racingcar.hexagon.domain.Vehicle;

public class RandomDriverTest {
    private final RandomDriver randomDriver = new RandomDriver();

    @Test
    void 확률_5할_검증() {
        final AtomicLong drivenCount = new AtomicLong(0);
        final AtomicLong moveCount = new AtomicLong(0);

        long testSize = 1_000_000;

        double tolerance = 1.0;

        Vehicle vehicle = new Vehicle() {
            @Override
            public void drive() {
                drivenCount.incrementAndGet();
                randomDriver.drive(this);
            }

            @Override
            public void move() {
                moveCount.incrementAndGet();
            }

            @Override
            public void stop() {
            }
        };

        for (long i = 0; i < testSize; i++) {
            vehicle.drive();
        }

        double rate = getErrorRate(drivenCount.get(), moveCount.get());

        assertThat(rate).isLessThan(tolerance);
    }

    private double getErrorRate(long total, long half) {
        long absError = Math.abs(2 * half - total);
        return (double) absError / total * 100;
    }

}
