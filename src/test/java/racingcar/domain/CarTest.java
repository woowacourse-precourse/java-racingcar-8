package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CarTest {
    @Test
    void 자동차_객체_생성_확인() {
        Car car = new Car("hwan2");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void 자동차_전진_확인() {
        Car car = new Car("hwan2");
        car.moveOrStop(5);
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 자동차_정지_확인() {
        Car car = new Car("hwan2");
        car.moveOrStop(1);
        assertThat(car.getPosition()).isEqualTo(0);
    }
}
