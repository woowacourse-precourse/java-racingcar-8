package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    @DisplayName("move() 테스트")
    void moveTest() {
        // given
        Car car = new Car("pobi");

        // when
        car.move();

        // then
        assertThat(car.toString()).isEqualTo("pobi : -");
    }
}