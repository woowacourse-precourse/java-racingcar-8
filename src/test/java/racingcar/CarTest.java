package racingcar;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import racingcar.car.Car;

class CarTest {

    @Test
    public void 이름이_6자_이상_테스트() {
        assertThrows(IllegalArgumentException.class, () -> Car.create("123456"));
    }

    @Test
    public void 자동차_움직임_테스트() {
        Car car = Car.create("test");
        car.move();
        car.move();
        assertEquals(2, car.getPosition());
    }


}