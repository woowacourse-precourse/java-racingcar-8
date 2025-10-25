package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


class CarTest {
    @Test
    @DisplayName("Car를 생성하면 초기 위치는 0이다.")
    void car_position_is_zero() {
        Car car = Car.createCar("pobi");

        int position = car.getPosition();

        assertThat(position).isZero();
    }

    @Test
    @DisplayName("move 메서드를 호출하면 위치가 1 증가한다.")
    void move_one() {
        Car car = Car.createCar("pobi");

        car.move();

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("자동차 이름이 5자를 넘기면 예외를 발생시킨다.")
    void createCar_with_name_longer_than_5_throws_exception() {
        String name = "abcdef";

        assertThatThrownBy(() -> Car.createCar(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하만 가능합니다.");
    }
}