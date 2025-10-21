package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void move() throws Exception {
        //given
        Car car = new Car("zzzzz");

        //when
        car.move(() -> true);

        //then
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void notMove() throws Exception {
        //given
        Car car = new Car("zzzzz");

        //when
        car.move(() -> false);

        //then
        assertThat(car.getPosition()).isZero();
    }

    @Test
    void validateName() throws Exception {
        //given

        //expect
        assertThatThrownBy(() -> new Car("zzzzzzzzzz"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하만 가능합니다");

    }

}