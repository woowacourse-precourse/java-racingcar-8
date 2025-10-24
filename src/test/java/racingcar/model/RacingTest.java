package racingcar.model;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class RacingTest {

    @Test
    void 객체_복사_확인() {
        Racing racing = new Racing(1, List.of(new Car("유어진")));
        Racing clone = racing.selfClone();

        Car car = racing.getCars().getFirst();
        Car cloneCar = clone.getCars().getFirst();
        System.out.println(car);
        System.out.println(cloneCar);

        boolean isEqual = car == cloneCar;

        assertThat(isEqual)
                .isEqualTo(false);
    }
}