package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void 이름_길이_예외_테스트() {
        // given
        String name = "sixsix";

        // when, then
        assertThatThrownBy(() -> new Car(name)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 빈_이름_예외_테스트() {
        // given
        String name = "";

        // when, then
        assertThatThrownBy(() -> new Car(name)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이동_테스트() {
        // given
        Car car = new Car("mycar");

        // when
        car.move();

        // then
        assertThat(car.getPosition()).isEqualTo(1);
    }
}
