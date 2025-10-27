package racingcar;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {

    @Test
    void 자동차_이름이_정상적으로_저장된다() {
        Car car = new Car("pobi");
        assertThat(car.getName()).isEqualTo("pobi");
    }

    @Test
    void 랜덤값이_4_이상일_때_전진한다() {
        Car car = new Car("pobi");

        int initialPosition = car.getPosition();
        for (int i = 0; i < 100; i++) {
            car.move();
        }

        assertThat(car.getPosition()).isGreaterThan(initialPosition);
    }
}
