package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.strategy.MoveStrategy;

import static org.assertj.core.api.Assertions.assertThat;

class CarsWinnerTest {

    private static class AlwaysMove implements MoveStrategy { public boolean movable() { return true; } }
    private static class AlwaysStop implements MoveStrategy { public boolean movable() { return false; } }

    @Test
    @DisplayName("모두가 동일하게 2칸 이동하면 전원이 공동 우승")
    void winners_allTie() {
        Cars cars = Cars.from(java.util.List.of("a","b","c"));
        cars.moveAll(new AlwaysMove());
        cars.moveAll(new AlwaysMove());
        assertThat(cars.winnerNames()).containsExactlyInAnyOrder("a","b","c");
    }

    @Test
    @DisplayName("일부만 이동하면 이동한 자동차가 우승")
    void winners_single() {
        Cars cars = Cars.from(java.util.List.of("a","b"));
        cars.moveAll(new AlwaysMove()); // a:1, b:1
        cars.moveAll(new AlwaysStop()); // a:1, b:1
        // a 한 번 더 전진
        cars.asList().getFirst().move(new AlwaysMove()); // a:2
        assertThat(cars.winnerNames()).containsExactly("a");
    }
}
