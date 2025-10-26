package racingcar;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {
    @Test
    void random값이4이상이면전진한다() {
        Car car = new Car("pobi");
        FixedNumber picker = new FixedNumber(4);

        car.move(picker.next());

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void random값이3이하면멈춘다() {
        Car car = new Car("pobi");
        FixedNumber picker = new FixedNumber(3);

        car.move(picker.next());

        assertThat(car.getPosition()).isEqualTo(0);
    }
}
