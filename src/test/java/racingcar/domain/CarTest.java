package racingcar.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class CarTest {

    @Test
    void 이름이_5자를_초과하면_예외가_발생한다() {
        assertThatThrownBy(() -> new Car("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이동_가능하면_위치가_1_증가한다() {
        Car car = new Car("test");
        car.move(true);
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 이동_불가능하면_위치가_증가하지_않는다() {
        Car car = new Car("test");
        car.move(false);
        assertThat(car.getPosition()).isEqualTo(0);
    }
}
