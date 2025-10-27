package racingcar;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;

class RacingTest {

    @Test
    void 시도_횟수_1() {

        Car car1 = Car.getInstance("momo");
        Car car2 = Car.getInstance("pobi");
        Car car3 = Car.getInstance("harry");

        List<Car> carList = List.of(car1, car2, car3);

        Cars cars = Cars.getInstance(carList);

        assertThatCode(() -> Racing.getInstance(cars, 1).start())
                .doesNotThrowAnyException();
    }

    @Test
    void 시도_횟수_0일때_예외발생() {

        Car car1 = Car.getInstance("momo");
        Car car2 = Car.getInstance("pobi");
        Car car3 = Car.getInstance("harry");

        List<Car> carList = List.of(car1, car2, car3);

        Cars cars = Cars.getInstance(carList);

        assertThatThrownBy(() -> Racing.getInstance(cars, 0).start())
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도_횟수_음수일때_예외발생() {
        Car car1 = Car.getInstance("momo");
        Car car2 = Car.getInstance("pobi");
        Car car3 = Car.getInstance("harry");

        List<Car> carList = List.of(car1, car2, car3);

        Cars cars = Cars.getInstance(carList);

        assertThatThrownBy(() -> Racing.getInstance(cars, 0).start())
                .isInstanceOf(IllegalArgumentException.class);
    }

}
