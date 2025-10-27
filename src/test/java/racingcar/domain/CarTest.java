package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @DisplayName("값이 4 이상이면 자동차 위치가 1 증가한다")
    @Test
    void 값이_4_이상이면_전진() {
        Car car = new Car("pobi"); // 시작 position = 0 가정

        car.moveIfPossible(4); // 전진 조건 충족

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @DisplayName("값이 3 이하이면 자동차 위치가 증가하지 않는다")
    @Test
    void 값이_4_미만이면_그대로() {
        Car car = new Car("pobi");

        car.moveIfPossible(3); // 전진 조건 불충족

        assertThat(car.getPosition()).isEqualTo(0);
    }
}