package racingcar.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {

    @Test
    void 자동차를_생성하면_위치는_0으로_초기화되어야_한다() {
        MovementStrategy dummyStrategy = () -> false;
        Car car = new Car("test", dummyStrategy);
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void 이동_전략이_true일_경우_Car의_위치는_1_증가해야_한다() {
        MovementStrategy alwaysMove = () -> true;
        Car car = new Car("test", alwaysMove);
        car.move();
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 이동_전략이_false일_경우_Car의_위치는_그대로_유지되어야_한다() {
        MovementStrategy neverMove = () -> false;
        Car car = new Car("test", neverMove);
        car.move();
        assertThat(car.getPosition()).isEqualTo(0);
    }
}
