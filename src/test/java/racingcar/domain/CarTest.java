package racingcar.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;

public class CarTest {

    @Test
    void 이름은_5자_이하만_가능() {
        assertThatThrownBy(() -> new Car("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void move_호출시_랜덤값_4이상이면_전진() {
        assertRandomNumberInRangeTest(() -> {
            Car car = new Car("pobi");
            car.move();
            assertThat(car.getPosition()).isEqualTo(1);
        }, 4);
    }

    @Test
    void getStatus_형식_확인() {
        Car car = new Car("pobi");
        assertThat(car.getStatus()).isEqualTo("pobi : ");
    }
}
