package racingcar;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingTest {

    @Nested
    class Racing은 {

        @Test
        void 올바른_인자가_들어오면_객체가_생성된다() {
            //given
            List<Car> cars = List.of(Car.create("Ray1"), Car.create("Ray2"));
            int moveTimes = 4;

            //when
            Racing racing = Racing.create(cars, moveTimes);

            //then
            assertThat(racing.getCars()).isEqualTo(cars);
            assertThat(racing.getMoveTimes()).isEqualTo(moveTimes);
        }
    }

}