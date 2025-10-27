package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Car")
class CarTest {

    @Test
    @DisplayName("자동차 생성 시 이름이 설정되고 이동 거리가 0으로 초기화된다")
    void carConstructor() {
        // given
        String carName = "pobi";

        // when
        Car car = new Car(carName);

        // then
        assertThat(car.getName()).isEqualTo(carName);
        assertThat(car.getDistance()).isEqualTo(0);
    }
}
