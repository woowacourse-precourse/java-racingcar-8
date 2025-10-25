package racingcar;


import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {

    @Test
    void 전진하면_위치가_증가합니다() {
        Car car = new Car("pobi");
        car.moveForward();
        car.moveForward();
        assertThat(car.getPosition()).isEqualTo(2);
    }
}
