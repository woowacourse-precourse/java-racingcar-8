package racingcar.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CarsTest {

    private final MovementStrategy ALWAYS_MOVE = () -> true;
    private final MovementStrategy NEVER_MOVE = () -> false;

    @Test
    void 모든_자동차가_이동_전략에_따라_일괄적으로_움직여야_한다() {
        Car pobi = new Car("pobi", ALWAYS_MOVE);
        Car woni = new Car("woni", NEVER_MOVE);
        Cars cars = new Cars(List.of(pobi, woni));
        cars.moveAll();
        assertThat(pobi.getPosition()).isEqualTo(1);
        assertThat(woni.getPosition()).isEqualTo(0);
    }

    @Test
    void 가장_많이_이동한_자동차_단일이_우승자로_반환되어야_한다() {
        Car pobi = new Car("pobi", ALWAYS_MOVE);
        Car woni = new Car("woni", NEVER_MOVE);
        Cars cars = new Cars(List.of(pobi, woni));
        for (int i = 0; i < 3; i++) {
            pobi.move();
        }
        List<Car> winners = cars.findWinners();
        assertThat(winners).containsExactly(pobi);
        assertThat(winners).doesNotContain(woni);
    }

    @Test
    void 최대_이동_거리가_같은_자동차가_모두_우승자로_반환되어야_한다() {
        Car pobi = new Car("pobi", ALWAYS_MOVE);
        Car woni = new Car("woni", NEVER_MOVE);
        Car jun = new Car("jun", ALWAYS_MOVE);
        Cars cars = new Cars(List.of(pobi, woni, jun));
        pobi.move();
        jun.move();
        List<Car> winners = cars.findWinners();
        assertThat(winners).containsExactlyInAnyOrder(pobi, jun);
        assertThat(winners).doesNotContain(woni);
    }
}