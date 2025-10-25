package racingcar.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class CarTest {
    @Test
    void 이름으로_차_생성() {
        Car car = new Car("pobi");
        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void 차이름_5자초과_예외처리() {
        assertThatThrownBy(() -> new Car("pobiiiii"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("차 이름은 5자 이하여야 합니다.");
    }

    @Test
    void 차이름_없으면_예외처리() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("차 이름은 비어 있을 수 없습니다.");
    }

    @Test
    void 차_움직이기() {
        Car car = new Car("pobi");
        car.move();
        assertThat(car.getPosition()).isEqualTo(1);
    }
}