package racingcar.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CarTest {
    @Test
    void 이름이_5자를_초과할_경우_예외를_던진다() {
        String name = "abcdef";

        Assertions.assertThrows(IllegalArgumentException.class, () -> Car.fromName(name));
    }

    @Test
    void 이름이_비어_있을_경우_예외를_던진다() {
        String name = " ";

        Assertions.assertThrows(IllegalArgumentException.class, () -> Car.fromName(name));
    }

    @Test
    void 정상적인_이름의_경우_정상적으로_통과한다() {
        String name = "james";

        Assertions.assertDoesNotThrow(() -> Car.fromName(name));
    }

    @Test
    void 이동_조건을_만족할_경우_앞으로_전진한다() {
        Car car = Car.fromName("pobi");
        car.moveForward(() -> true);

        Assertions.assertEquals(1, car.getCarInfo().location());
    }

    @Test
    void 이동_조건을_만족하지_않을_경우_움직이지_않는다() {
        Car car = Car.fromName("pobi");
        car.moveForward(() -> false);

        Assertions.assertEquals(0, car.getCarInfo().location());

    }

    @Test
    void 자동차_정보를_정상적으로_가져온다() {
        Car car = Car.fromName("pobi");
        car.moveForward(() -> true);

        CarInfo carInfo = car.getCarInfo();

        Assertions.assertEquals("pobi", carInfo.name());
        Assertions.assertEquals(1, carInfo.location());
    }
}
