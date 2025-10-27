package racingcar;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class CarTest {
    @Test
    void 자동차_생성_테스트() {
        // given
        String carName = "pobi";

        // when
        Car car = new Car(carName);

        // then
        assertThat(car.getName()).isEqualTo(carName);
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void 자동차_전진_테스트() {
        // given
        Car car = new Car("pobi");
        int forwardNumber = 4; // 4 이상은 전진

        // when
        car.tryMove(forwardNumber);

        // then
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 자동차_정지_테스트() {
        // given
        Car car = new Car("pobi");
        int stopNumber = 3; // 3 이하는 정지

        // when
        car.tryMove(stopNumber);

        // then
        assertThat(car.getPosition()).isEqualTo(0);
    }
}