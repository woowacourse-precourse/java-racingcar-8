package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class CarTest {

    @Test
    @DisplayName("처음 위치는 0이다")
    void initial_position_zero() {
        Car car = new Car("pobi");
        assertThat(car.getPosition()).isZero();
    }

    @Test
    @DisplayName("moveIf(true)면 한 칸 전진한다")
    void move_when_true() {
        Car car = new Car("pobi");
        car.moveIf(true);
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("moveIf(false)면 전진하지 않는다")
    void not_move_when_false() {
        Car car = new Car("pobi");
        car.moveIf(false);
        assertThat(car.getPosition()).isEqualTo(0);
    }
}
