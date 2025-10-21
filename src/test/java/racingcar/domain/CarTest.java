package racingcar.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    @DisplayName("자동차 객체를 생성할 수 있다.")
    void should_create_car_object() {
//        Car car = new Car();
//        assertNotNull(car);
    }

    @Test
    @DisplayName("자동차 이름을 올바르게 설정할 수 있다.")
    void should_set_car_name_correctly() {
        String carName = "msk226";
        Car car = new Car(carName);
    }

}