package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Driver")
class DriverTest {

    static class TestDriver extends Driver {
        private final int signal;

        TestDriver(Car car, int signal) {
            super(car);
            this.signal = signal;
        }

        @Override
        protected int generateSignal() {
            return signal;
        }
    }

    @Test
    @DisplayName("랜덤값이 4 이상이면 자동차가 전진한다")
    void MovesIfSignalIsFourOrAbove() {
        // given
        Car car = new Car("pobi");
        Driver driver = new TestDriver(car, 7);

        // when
        driver.controlCar();

        // then
        assertThat(car.getDistance()).isEqualTo(1);
    }

    @Test
    @DisplayName("랜덤값이 4 미만이면 자동차가 정지한다")
    void StopsIfSignalIsBelowFour() {
        // given
        Car car = new Car("pobi");
        Driver driver = new TestDriver(car, 2);

        // when
        driver.controlCar();

        // then
        assertThat(car.getDistance()).isEqualTo(0);
    }
}
