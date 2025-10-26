package racingcar.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    void Should_ForwardOrStay_When_Forward() {
        // given
        Car car = new Car("aaa");

        // when
        car.forward();

        // then
        assertThat(car.getForwardCount()).isIn(0, 1);
    }
}