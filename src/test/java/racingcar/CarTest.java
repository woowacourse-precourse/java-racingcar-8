package racingcar;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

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

    @Test
    void 자동차_이름이_5자를_초과하면_예외발생() {
        String longName = "abcdef";
        assertThatThrownBy(() -> new Car(longName))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차_이름이_빈_문자열이면_예외발생() {
        String emptyName = "";
        assertThatThrownBy(() -> new Car(emptyName))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
