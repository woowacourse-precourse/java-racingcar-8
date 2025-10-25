package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    @DisplayName("자동차는 이름을 가지고 생성된다")
    void 자동차_이름으로_생성() {
        Car car = new Car("pobi");
        assertThat(car.getName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("자동차의 초기 위치는 0이다")
    void 자동차_초기위치는_0() {
        Car car = new Car("pobi");
        assertThat(car.getPosition()).isZero();
    }

    @Test
    @DisplayName("move() 호출 시 위치가 1 증가한다")
    void 자동차_이동() {
        Car car = new Car("pobi");
        car.move();
        assertThat(car.getPosition()).isEqualTo(1);
    }
}
