package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class CarTest {
    @Test
    void 자동차_생성시_초기_위치는_0() {
        Car car = new Car("pobi");

        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void 자동차_이름_반환() {
        Car car = new Car("pobi");

        assertThat(car.getName()).isEqualTo("pobi");
    }
}