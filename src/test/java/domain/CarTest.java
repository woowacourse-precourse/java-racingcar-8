package domain;

import static domain.Car.THRESHOLD_VALUE;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void move_RandomNumberIsLargerThanThreshold_MoveCountPlusOne() {
        //given
        int testValue = THRESHOLD_VALUE + 1;
        Car car = new Car("name", new FixedNumberMaker(testValue));

        //when
        car.move();

        //then
        assertThat(car.getDistance().length()).isEqualTo(1);
    }
}