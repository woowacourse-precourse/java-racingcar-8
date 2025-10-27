package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    @DisplayName("move 메서드를 호출하면 position이 1 증가한다.")
    void move_Should_Increment_Position() {
        // given
        Car car = new Car("pobi");

        // when
        car.move();

        // then
        assertThat(car.getPosition()).isEqualTo(1);
    }
}
