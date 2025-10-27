package racingcar.domain;

import org.junit.jupiter.api.Test;
import racingcar.strategy.AlwaysMove;
import racingcar.strategy.NeverMove;

import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {

    @Test
    void 전략이_허용하면_전진() {
        Car car = new Car("pobi");
        car.move(new AlwaysMove());
        assertThat(car.position()).isEqualTo(1);
    }

    @Test
    void 전략이_거부하면_정지() {
        Car car = new Car("pobi");
        car.move(new NeverMove());
        assertThat(car.position()).isZero();
    }
}
