package racingcar;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Nested
    class Car는 {

        @Test
        void 올바른_인자가_들어오면_객체가_생성된다() {
            //given
            String carName = "Ray";
            int defaultDistance = 0;

            //when
            Car car = Car.create(carName);

            //then
            assertThat(car.getName()).isEqualTo(carName);
            assertThat(car.getDistance()).isEqualTo(defaultDistance);
        }
    }
}