package racingcar.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarTest {
    @Test
    void carNameValid() {
        Car car = new Car("pobi");
        assertThat(car.getName()).isEqualTo("pobi");
    }

    @Test
    void CarMoveValid() {
        Car car = new Car("pobi");
        car.move(4);
        assertThat(car.getDistance()).isEqualTo(1);
        car.move(9);
        assertThat(car.getDistance()).isEqualTo(2);
    }

    @Test
    void carMoveInvalid() {
        Car car = new Car("pobi");
        car.move(3);
        assertThat(car.getDistance()).isEqualTo(0);
    }
}
