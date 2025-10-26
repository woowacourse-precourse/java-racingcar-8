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
    void carNameInvalidEmpty() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 공백일 수 없습니다.");
    }

    @Test
    void carNameInvalidLongName() {
        assertThatThrownBy(() -> new Car("pobibi"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자를 초과할 수 없습니다.");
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
