package racingcar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WinnerFinderTest {

    @Test
    void 단독_우승자를_찾는다() {
        // given
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        car1.move(4);
        car1.move(5);
        car2.move(3);
        List<Car> cars = List.of(car1, car2);

        // when
        List<String> winners = WinnerFinder.findWinners(cars);

        // then
        assertThat(winners).containsExactly("pobi");
    }

    @Test
    void 공동_우승자를_찾는다() {
        // given
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Car car3 = new Car("jun");
        car1.move(4);
        car1.move(5);
        car2.move(3);
        car3.move(4);
        car3.move(5);
        List<Car> cars = List.of(car1, car2, car3);

        // when
        List<String> winners = WinnerFinder.findWinners(cars);

        // then
        assertThat(winners).containsExactly("pobi", "jun");
    }

    @Test
    void 모두_같은_위치면_모두_우승자다() {
        // given
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Car car3 = new Car("jun");
        List<Car> cars = List.of(car1, car2, car3);

        // when
        List<String> winners = WinnerFinder.findWinners(cars);

        // then
        assertThat(winners).containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 최대_이동_거리를_찾는다() {
        // given
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        car1.move(4);
        car1.move(5);
        car1.move(4);
        car2.move(4);
        List<Car> cars = List.of(car1, car2);

        // when
        List<String> winners = WinnerFinder.findWinners(cars);

        // then
        assertThat(winners).containsExactly("pobi");
    }
}

