package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CarTest {
    @Test
    void 자동차_객체_생성_확인() {
        Car car = new Car("hwan2");
        assertThat(car.getPosition()).isEqualTo(0);
    }
}
