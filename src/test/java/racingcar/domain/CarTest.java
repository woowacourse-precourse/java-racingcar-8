package racingcar.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {

    @Test
    void 자동차가_전진하면_location이_1증가() {
        //given
        Car car = new Car("test");

        //when
        car.move();

        //then
        assertThat(car.getLocation()).isEqualTo(1);
    }
}
