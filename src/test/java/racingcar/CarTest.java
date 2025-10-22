package racingcar;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarTest {

    @Test
    void 자동차_이름의_길이가_4인_경우_저장한다() {
        Car car = new Car("jinu");

        assertThat(car.getName()).isEqualTo("jinu");
    }

    @Test
    void 자동차_이름의_길이가_5인_경우_저장한다() {
        Car car = new Car("jinuu");

        assertThat(car.getName()).isEqualTo("jinuu");
    }

    @Test
    void 자동차_이름의_길이가_6인_경우_예외를_발생시킨다() {
        assertThatThrownBy(() -> new Car("jinjin"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차는_1만큼_전진한다() {
        Car car = new Car("test");

        car.addMove();
        assertThat(car.getMove()).isEqualTo(1);
    }
}
