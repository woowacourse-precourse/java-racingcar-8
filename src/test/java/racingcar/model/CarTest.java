package racingcar.model;

import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


public class CarTest {
    @Test
    void 차가_한_칸_앞으로_잘_가는_지() {
        // given
        Car car = new Car("carName");

        // when
        car.moveForward();

        // then
        assertThat(car.getPosition()).isEqualTo(1);
    }
}
