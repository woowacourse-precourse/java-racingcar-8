package domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void move_RandomNumberIsLargerThanThreshold_MoveCountPlusOne() {
        //given
        Car car = new Car("name", new FixedNumberMaker());

        //when
        car.move();

        //then
        assertThat(car.getDistance().length()).isEqualTo(1);
    }
}