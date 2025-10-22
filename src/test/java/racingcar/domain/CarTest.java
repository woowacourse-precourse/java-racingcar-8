package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    @DisplayName("자동차를 정상적으로 생성할 수 있다")
    void 자동차_생성() {
        String name = "테스트1";

        Car car = new Car(name);

        assertThat(car.getName()).isEqualTo(name);
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("자동차가 전진하면 위치가 증가한다")
    void 자동차_전진() {
        String name = "테스트1";

        Car car = new Car(name);
        car.move();

        assertThat(car.getPosition()).isEqualTo(1);
    }
}