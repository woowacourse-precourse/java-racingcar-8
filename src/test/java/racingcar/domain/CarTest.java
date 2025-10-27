package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @DisplayName("자동차는 4 이상일 때 전진한다")
    @Test
    void move_전진() {
        Car car = new Car("pobi");

        car.move(MOVING_FORWARD);
        car.move(MOVING_FORWARD + 1);

        assertThat(car.getPosition()).isEqualTo(2);
    }

    @DisplayName("자동차는 3 이하일 때 멈춘다")
    @Test
    void move_정지() {
        Car car = new Car("woni");

        car.move(STOP);
        car.move(STOP - 1);

        assertThat(car.getPosition()).isEqualTo(0);
    }

}