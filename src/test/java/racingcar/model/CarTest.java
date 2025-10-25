package racingcar.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    void 자동차_전진_테스트() {
        // given
        Car car = new Car("aaa");

        // when
        car.forward();

        // then
        assertThat(car.getForwardCount()).isIn(0, 1);
    }
}