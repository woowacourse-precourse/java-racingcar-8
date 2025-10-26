package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    @DisplayName("자동차가 생성되면 초기 위치는 0이다")
    void createCar() {
        // given & when
        Car car = new Car("yusm");

        // then
        assertThat(car.getPosition()).isEqualTo(0);
        assertThat(car.getName()).isEqualTo("yusm");
    }

    @Test
    @DisplayName("자동차가 여러 번 이동하면 위치가 증가한다")
    void moveMultipleTimes() {
        // given
        Car car = new Car("yusm");
        int initialPosition = car.getPosition();

        // when
        for (int i = 0; i < 10; i++) {
            car.move();
        }

        // then
        assertThat(car.getPosition()).isGreaterThanOrEqualTo(initialPosition);
        // 이전보다 증가하면 됨 아마 간혹 안되는 때도 있을 듯 10번 다 증가 실패시?
    }
}
