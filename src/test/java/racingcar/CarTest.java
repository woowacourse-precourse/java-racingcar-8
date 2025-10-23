package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    @DisplayName("자동차 전진 테스트")
    void moveTest() {
        // given
        Car car = new Car("자동차", 0);

        // when
        car.move();

        // then
        assertThat(car.distance).isEqualTo(1);
    }
}