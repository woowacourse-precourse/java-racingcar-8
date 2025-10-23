package racingcar.helper;

import static java.util.stream.Collectors.toCollection;
import static org.assertj.core.api.Assertions.assertThat;
import static racingcar.helper.MovableState.FORWARD;
import static racingcar.helper.MovableState.IDLE;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.hexagon.domain.Driver;
import racingcar.hexagon.domain.Vehicle;

public class SequentialDriverTest {

    private final AtomicReference<MovableState> lastState = new AtomicReference<>();
    private SequentialDriver driver;

    @BeforeEach
    void setUp() {
        Queue<MovableState> states = Stream.of(FORWARD, IDLE, FORWARD, IDLE)
                .collect(toCollection(ArrayDeque::new));

        driver = new SequentialDriver(states);
    }

    @Test
    void 지정한대로_운전() {

        Vehicle vehicle = new Vehicle() {
            final Driver randomDriver = driver;

            @Override
            public void drive() {
                randomDriver.drive(this);
            }

            @Override
            public void move() {
                lastState.set(FORWARD);
            }

            @Override
            public void stop() {
                lastState.set(IDLE);
            }
        };

        vehicle.drive();
        assertThat(lastState.get()).isEqualTo(FORWARD);

        vehicle.drive();
        assertThat(lastState.get()).isEqualTo(IDLE);

        vehicle.drive();
        assertThat(lastState.get()).isEqualTo(FORWARD);

        vehicle.drive();
        assertThat(lastState.get()).isEqualTo(IDLE);
    }
}
