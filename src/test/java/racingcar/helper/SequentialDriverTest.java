package racingcar.helper;

import static org.assertj.core.api.Assertions.assertThat;
import static racingcar.helper.MovableState.MOVE;
import static racingcar.helper.MovableState.STOP;

import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.hexagon.domain.Vehicle;

public class SequentialDriverTest {

    private final AtomicReference<MovableState> lastState = new AtomicReference<>();
    private SequentialDriver driver;

    @BeforeEach
    void setUp() {
        driver = new SequentialDriver(MOVE, STOP, MOVE, STOP);
    }

    @Test
    void 지정한대로_운전() {

        Vehicle vehicle = new Vehicle() {

            @Override
            public void move() {
                lastState.set(MOVE);
            }

            @Override
            public void stop() {
                lastState.set(STOP);
            }
        };

        driver.drive(vehicle);
        assertThat(lastState.get()).isEqualTo(MOVE);

        driver.drive(vehicle);
        assertThat(lastState.get()).isEqualTo(STOP);

        driver.drive(vehicle);
        assertThat(lastState.get()).isEqualTo(MOVE);

        driver.drive(vehicle);
        assertThat(lastState.get()).isEqualTo(STOP);
    }
}
