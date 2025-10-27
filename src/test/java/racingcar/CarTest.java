package racingcar;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void 이름이_5자_초과하면_예외() {
        assertThatThrownBy(() -> new Car("pobi123"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이름이_비어있으면_예외() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 값이_4이상이면_전진() {
        assertRandomNumberInRangeTest(
                () -> {
                    Car car = new Car("pobi");
                    car.move();
                    assertThat(car.getPosition()).isEqualTo(1);
                },
                4
        );
    }
}