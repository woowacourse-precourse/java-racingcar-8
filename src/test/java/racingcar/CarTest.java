package racingcar;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import racingcar.car.Car;

class CarTest {
    @Test
    public void 이름이_6자_이상_테스트(){
        assertThrows(IllegalArgumentException.class, () -> Car.create("123456"));
    }

}