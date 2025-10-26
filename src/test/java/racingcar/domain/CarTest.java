package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CarTest {
    @Test
    void 전진_테스트() {
        Car car = new Car("pobi");

        car.moveForward();
        car.moveForward();

        assertThat(car.getMoveCount()).isEqualTo(2);
    }

    @Test
    void 초기값_확인_테스트() {
        Car car = new Car("pobi");

        assertThat(car.getMoveCount()).isEqualTo(0);
    }
}