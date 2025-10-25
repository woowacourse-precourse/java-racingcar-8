package racingcar;

import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CarTest {


    @Test
    void 숫자가_4이상이면_전진한다() {
        Car car = new Car("pobi", new FixedGenerator(7)); // 7 >= 4
        car.moveIfPossible();
        assertEquals(1, car.getPosition());
        assertEquals("pobi", car.getName());
    }

    @Test
    void 숫자가_4미만이면_전진하지_않는다() {
        Car car = new Car("woni", new FixedGenerator(2)); // 2 < 4
        car.moveIfPossible();
        assertEquals(0, car.getPosition());
    }

    @Test
    void 여러번_조건만족하면_위치는_누적해서증가한다() {
        Car car = new Car("jun", new FixedGenerator(8)); // 항상 8
        car.moveIfPossible();
        car.moveIfPossible();
        car.moveIfPossible();
        assertEquals(3, car.getPosition());
    }
}
