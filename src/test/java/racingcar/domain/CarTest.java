package racingcar.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    @DisplayName("자동차 이름을 올바르게 설정할 수 있다.")
    void should_set_car_name_correctly() {
        String carName = "msk";
        Car car = new Car(carName);
        assertEquals(carName, car.name());
    }

    @Test
    @DisplayName("자동차 생성 시 초기 위치는 0이다.")
    void should_initialize_car_position_to_zero() {
        Car car = new Car("msk");
        assertEquals(0, car.position());
    }

    @Test
    @DisplayName("자동차 이름이 빈 문자열일 때 예외가 발생한다.")
    void should_throw_exception_for_empty_car_name() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Car("");
        });
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과할 때 예외가 발생한다.")
    void should_throw_exception_for_long_car_name() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Car("abcdef");
        });
    }

    @Test
    @DisplayName("자동차가 이동 조건을 만족할 때 위치가 증가한다.")
    void should_move_car_when_condition_met() {
        Car car = new Car("msk");
        car.move(true);
        assertEquals(1, car.position());
    }

    @Test
    @DisplayName("자동차가 이동 조건을 만족하지 않을 때 위치가 증가하지 않는다.")
    void should_not_move_car_when_condition_not_met() {
        Car car = new Car("msk");
        car.move(false);
        assertEquals(0, car.position());
    }
}
