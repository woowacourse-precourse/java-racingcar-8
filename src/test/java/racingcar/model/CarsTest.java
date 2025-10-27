package racingcar.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class CarsTest {

    @Test
    void 단독_우승자_검증() {
        Car car1 = new Car("부릉이");
        Car car2 = new Car("따릉이");
        car1.move(true);
        car1.move(true);
        car2.move(true);

        Cars cars = new Cars(List.of(car1, car2));
        List<Car> winners = cars.findWinners();

        assertThat(winners).extracting(Car::getName).containsExactly("부릉이");
    }

    @Test
    void 공동_우승자_검증() {
        Car car1 = new Car("부릉이");
        Car car2 = new Car("따릉이");
        car1.move(true);
        car2.move(true);

        Cars cars = new Cars(List.of(car1, car2));
        List<Car> winners = cars.findWinners();

        assertThat(winners).extracting(Car::getName).containsExactlyInAnyOrder("부릉이", "따릉이");
    }
}
