package racingcar.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {
    @Test
    void 이동_가능하면_위치가_1_증가() {
        Car car = new Car("pobi");
        car.move(true);
        assertThat(car.position()).isEqualTo(1);
    }

    @Test
    void 이동_불가능하면_위치가_증가하지_않는다() {
        Car car = new Car("pobi");
        car.move(false);
        assertThat(car.position()).isEqualTo(0);
    }
}
