package racingcar.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    @DisplayName("자동차 이름을 올바르게 설정할 수 있다.")
    void should_set_car_name_correctly() {
        String carName = "msk";
        Car car = new Car(carName);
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

}