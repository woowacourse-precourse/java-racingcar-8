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

        class MyVehicle implements Vehicle<MyVehicle> {

            @Override
            public MyVehicle move() {
                lastState.set(MOVE);
                return this;
            }

            @Override
            public MyVehicle stop() {
                lastState.set(STOP);
                return this;
            }
        }
        
        MyVehicle vehicle = new MyVehicle();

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
