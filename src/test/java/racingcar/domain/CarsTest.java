package racingcar.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CarsTest {

    @Test
    void 단독_우승자_테스트() {
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");

        // 테스트 전략 : pobi만 항상 전진
        MoveStrategy alwaysMove = () -> true;
        MoveStrategy neverMove = () -> false;

        pobi.moveIf(alwaysMove);
        woni.moveIf(neverMove);

        Cars cars = new Cars(List.of(pobi, woni));

        assertThat(cars.winners()).containsExactly("pobi");
    }

    @Test
    void 공동_우승자_테스트() {
        Car pobi = new Car("pobi");
        Car jun = new Car("jun");

        MoveStrategy alwaysMove = () -> true;

        pobi.moveIf(alwaysMove);
        jun.moveIf(alwaysMove);

        Cars cars = new Cars(List.of(pobi, jun));

        assertThat(cars.winners()).containsExactlyInAnyOrder("pobi", "jun");
    }
}
