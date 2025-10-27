package racingcar.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class CarTest {

    @Test
    void 이름_5자_초과_예외() {
        assertThatThrownBy(() -> new Car("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 전진_성공시_위치증가() {
        Car car = new Car("pobi");
        car.move(true);
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 전진_실패시_위치유지() {
        Car car = new Car("pobi");
        car.move(false);
        assertThat(car.getPosition()).isEqualTo(0);
    }
}
