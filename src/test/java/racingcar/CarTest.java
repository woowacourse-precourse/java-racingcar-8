package racingcar;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    void 전진_테스트() {
        Car car = new Car("pobi");

        car.moveForward();

        assertThat(car.getMoveCount()).isEqualTo(1);
    }
}