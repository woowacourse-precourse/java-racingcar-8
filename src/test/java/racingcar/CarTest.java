package racingcar;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 자동차_이름_저장_테스트() {
        String name = "pobi";
        Car car = new Car(name);

        String savedName = car.getName();

        assertThat(savedName).isEqualTo(name);
    }

    @Test
    void 자동차_전진_테스트() {
        Car car = new Car("pobi");

        car.move(MOVING_FORWARD);

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 자동차_정지_테스트() {
        Car car = new Car("pobi");

        car.move(STOP);

        assertThat(car.getPosition()).isEqualTo(0);
    }
}
