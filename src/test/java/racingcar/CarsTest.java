package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class CarsTest {

    @Test
    void 가장_긴_거리_테스트() {
        // given
        Car car1 = new Car("car1");
        Car car2 = new Car("car2");
        car1.move();
        car1.move();
        car2.move();

        Cars cars = new Cars(List.of(car1, car2));

        // when
        int longestDistance = cars.getLongestDistance();

        // then
        assertThat(longestDistance).isEqualTo(2);
    }

    @Test
    void 우승자_테스트() {
        // given
        Car car1 = new Car("car1");
        Car car2 = new Car("car2");
        car1.move();
        car1.move();
        car1.move();
        car2.move();

        Cars cars = new Cars(List.of(car1, car2));

        // when
        int longestDistance = cars.getLongestDistance();
        List<String> winners = cars.getWinners(longestDistance);

        // then
        assertThat(longestDistance).isEqualTo(3);
        assertThat(winners).contains("car1");
    }

    @Test
    void 우승자_여러명_테스트() {
        // given
        Car car1 = new Car("car1");
        Car car2 = new Car("car2");
        Car car3 = new Car("car3");
        car1.move();
        car2.move();
        car3.move();
        car1.move();
        car2.move();

        Cars cars = new Cars(List.of(car1, car2, car3));

        // when
        List<String> winners = cars.getWinners(2);

        // then
        assertThat(winners).contains("car1", "car2");
    }
}
