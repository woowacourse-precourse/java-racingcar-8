package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    @DisplayName("자동차 생성 시 이름이 설정되어야 한다")
    void createCarWithName() {
        Car car = new Car("pobi");

        assertThat(car.getName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("자동차 생성 시 초기 위치는 0이어야 한다")
    void createCarWithInitialPosition() {
        Car car = new Car("pobi");

        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("자동차는 현재 위치를 반환해야 한다")
    void getCarPosition() {
        Car car = new Car("pobi");

        assertThat(car.getPosition()).isEqualTo(0);
    }
}