package racingcar;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

class RacingUtilTest {

    @Nested
    class RacingUtil은 {

        @Test
        void 레이싱_시작_시_오류가_발생하지_않는다() {
            //given
            List<Car> cars = List.of(Car.create("Ray1"), Car.create("Ray2"));
            int moveTimes = 6;

            Racing racing = Racing.create(cars, moveTimes);
            RacingUtil racingUtil = new RacingUtil();

            //expect
            Assertions.assertDoesNotThrow(() -> racingUtil.startRacing(racing));
        }
    }

}