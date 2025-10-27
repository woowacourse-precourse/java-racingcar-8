package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CarTest {
    @Test
    void 자동차_생성() {
        // given
        Name name = new Name("pobi");

        // when
        Car car = Car.of(name);

        // then
        assertThat(car.getName()).isEqualTo(name);
        assertThat(car.getName().value()).isEqualTo("pobi");
    }

    @Test
    void 자동차_초기_위치는_0() {
        // given
        Name name = new Name("pobi");

        // when
        Car car = Car.of(name);

        // then
        assertThat(car.getPosition().value()).isZero();
    }
}
