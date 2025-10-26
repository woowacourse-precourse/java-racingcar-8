package racingcar.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.dto.CarDto;

class CarTest extends NsTest {

    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    @DisplayName("무작위 값이 4 이상일 경우 자동차는 전진한다.")
    void car_Moves_When_Random_Is_4_Or_Greater() {

        Car car = new Car(new Name("pobi"));
        assertRandomNumberInRangeTest(
                () -> {
                    car.move();
                },
                MOVING_FORWARD
        );

        CarDto dto = car.toDto();
        assertThat(dto.position()).isEqualTo(1);
    }

    @Test
    @DisplayName("무작위 값이 3 이하일 경우 자동차는 멈춘다.")
    void car_Stops_When_Random_Is_3_Or_Less() {
        // given
        Car car = new Car(new Name("woni"));
        assertRandomNumberInRangeTest(
                () -> {
                    car.move();
                },
                STOP
        );

        // then
        CarDto dto = car.toDto();
        assertThat(dto.position()).isEqualTo(0);
    }

    @Override
    protected void runMain() {
    }
}
