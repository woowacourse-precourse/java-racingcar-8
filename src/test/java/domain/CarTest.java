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

    @Test
    void 이름_부여_테스트() {
        Car car = new Car("ruler", 0);
        
        assertThat(car.getName()).isEqualTo("ruler");
    }

    @Test
    void 이름_길이_예외_테스트() {
        assertThatThrownBy(() -> {
            Car car = new Car("canyon", 0);
        }).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("이름의 최대 길이는 5글자 입니다.");
    }
}