package racingcar;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WinnerCalculatorTest {
    private final WinnerCalculator calculator = new WinnerCalculator();

    @Test
    void 최대_이동_거리_계산() {
        List<Car> cars = new ArrayList<>();
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        car1.move();
        car1.move();
        car2.move();
        cars.add(car1);
        cars.add(car2);

        int maxPosition = calculator.calculateMaxPosition(cars);
        assertThat(maxPosition).isEqualTo(2);
    }

    @Test
    void 단독_우승자() {
        List<Car> cars = new ArrayList<>();
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        car1.move();
        car1.move();
        car2.move();
        cars.add(car1);
        cars.add(car2);

        List<String> winners = calculator.findWinners(cars);
        assertThat(winners).hasSize(1);
        assertThat(winners).contains("pobi");
    }

    @Test
    void 공동_우승자() {
        List<Car> cars = new ArrayList<>();
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        car1.move();
        car1.move();
        car2.move();
        car2.move();
        cars.add(car1);
        cars.add(car2);

        List<String> winners = calculator.findWinners(cars);
        assertThat(winners).hasSize(2);
        assertThat(winners).contains("pobi", "woni");
    }
}