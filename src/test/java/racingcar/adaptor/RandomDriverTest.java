package racingcar.adaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.data.Offset.offset;

import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.Test;
import racingcar.hexagon.domain.Vehicle;

public class RandomDriverTest {
    private final RandomDriver randomDriver = new RandomDriver();

    @Test
    void 확률_6할_검증() {
        final long drivenCount = 1_000_000;
        final AtomicLong moveCount = new AtomicLong(0);
        final double tolerancePercent = 1.0;

        class CountingVehicle implements Vehicle<CountingVehicle> {
            @Override
            public CountingVehicle move() {
                moveCount.incrementAndGet();
                return this;
            }

            @Override
            public CountingVehicle stop() {
                return this;
            }
        }

        CountingVehicle vehicle = new CountingVehicle();

        for (long i = 0; i < drivenCount; i++) {
            randomDriver.drive(vehicle);
        }

        double moveRate = (double) moveCount.get() / drivenCount * 100;

        assertThat(moveRate).isCloseTo(60.0, offset(tolerancePercent));
    }
}
