package domain;

import static camp.nextstep.edu.missionutils.test.Assertions.*;
import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CarTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 이동_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    Car car = new Car("hello", 0);
                    car.move();
                    assertThat(car.getMoveCount()).isEqualTo(1);
                },
                MOVING_FORWARD
        );
    }

    @Test
    void 정지_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    Car car = new Car("hello", 0);
                    car.move();
                    assertThat(car.getMoveCount()).isEqualTo(0);
                },
                STOP
        );
    }
}