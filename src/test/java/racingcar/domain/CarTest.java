package racingcar.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarTest {

    @Test
    void 자동차_생성_테스트() {
        Car car = new Car("pobi");
        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void 이름이_5자를_초과하면_예외_발생() {
        assertThatThrownBy(() -> new Car("pobiii"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이름이_공백이면_예외_발생() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 숫자_4_이상이면_전진() {
        Car car = new Car("pobi");
        car.moveForward(4);
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 숫자_3_이하면_정지() {
        Car car = new Car("pobi");
        car.moveForward(3);
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void 여러번_이동_테스트() {
        Car car = new Car("pobi");
        car.moveForward(5);  // 1 (5 >= 4)
        car.moveForward(2);  // 1 (2 < 4)
        car.moveForward(7);  // 2 (7 >= 4)
        car.moveForward(4);  // 3 (4 >= 4)
        assertThat(car.getPosition()).isEqualTo(3);
    }
}
