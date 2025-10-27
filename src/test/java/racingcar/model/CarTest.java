package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class CarTest {

    @Test
    void 이름_없음_예외() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 비어 있을 수 없습니다");
    }

    @Test
    void 이름_길이_5자_초과_예외() {
        assertThatThrownBy(() -> new Car("부릉부릉부릉이"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름은 5자 이하만 가능합니다");
    }

    @Test
    void 이동_성공_시_거리_증가() {
        Car car = new Car("부릉이");
        car.move(true);
        assertThat(car.getDistance()).isEqualTo(1);
    }

    @Test
    void 이동_실패_시_거리_유지() {
        Car car = new Car("부릉이");
        car.move(false);
        assertThat(car.getDistance()).isZero();
    }
}
