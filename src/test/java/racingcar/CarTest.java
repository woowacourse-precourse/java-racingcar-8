package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

public class CarTest {

    @Test
    void 자동차_전진() {
        Car car = new Car("pobi");
        car.moveForward();
        assertThat(car.getCurrentPosition()).isEqualTo(1);
    }
}
