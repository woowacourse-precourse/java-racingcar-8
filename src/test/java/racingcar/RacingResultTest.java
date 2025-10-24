package racingcar;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingResultTest {

    @Test
    void 단독_우승자_찾기() {
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Car car1 = new Car("pobi", moveStrategy);
        car1 = car1.move();
        car1 = car1.move();

        Car car2 = new Car("woni", moveStrategy);
        car2 = car2.move();

        Car car3 = new Car("jun", moveStrategy);

        Cars cars = new Cars(List.of(car1, car2, car3));
        RacingResult racingResult = new RacingResult();
        List<String> winners = racingResult.findWinners(cars);

        assertThat(winners).hasSize(1);
        assertThat(winners).contains("pobi");
    }

    @Test
    void 공동_우승자_찾기() {
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Car car1 = new Car("pobi", moveStrategy);
        car1 = car1.move();
        car1 = car1.move();

        Car car2 = new Car("woni", moveStrategy);
        car2 = car2.move();
        car2 = car2.move();

        Car car3 = new Car("jun", moveStrategy);
        car3 = car3.move();

        Cars cars = new Cars(List.of(car1, car2, car3));
        RacingResult racingResult = new RacingResult();
        List<String> winners = racingResult.findWinners(cars);

        assertThat(winners).hasSize(2);
        assertThat(winners).contains("pobi", "woni");
    }

    @Test
    void 모두_우승자인_경우() {
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Car car1 = new Car("pobi", moveStrategy);
        Car car2 = new Car("woni", moveStrategy);
        Car car3 = new Car("jun", moveStrategy);

        Cars cars = new Cars(List.of(car1, car2, car3));
        RacingResult racingResult = new RacingResult();
        List<String> winners = racingResult.findWinners(cars);

        assertThat(winners).hasSize(3);
        assertThat(winners).contains("pobi", "woni", "jun");
    }

    @Test
    void 한_대의_자동차만_있는_경우() {
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Car car = new Car("pobi", moveStrategy);
        car = car.move();

        Cars cars = new Cars(List.of(car));
        RacingResult racingResult = new RacingResult();
        List<String> winners = racingResult.findWinners(cars);

        assertThat(winners).hasSize(1);
        assertThat(winners).contains("pobi");
    }
}
