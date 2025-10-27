package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.strategy.MoveStrategy;

import static org.assertj.core.api.Assertions.assertThat;

class CarsWinnerTest {

    private static class AlwaysMove implements MoveStrategy { @Override public boolean movable(int n) { return true; } }
    private static class AlwaysStop implements MoveStrategy { @Override public boolean movable(int n) { return false; } }

    @Test
    @DisplayName("모두가 동일하게 2칸 이동하면 전원이 공동 우승")
    void winners_allTie() {
        Cars cars = Cars.from(java.util.List.of("a","b","c"));
        cars.moveAll(new AlwaysMove(), () -> 9); // 1라운드: 모두 전진
        cars.moveAll(new AlwaysMove(), () -> 9); // 2라운드: 모두 전진
        assertThat(cars.winnerNames()).containsExactlyInAnyOrder("a","b","c");
    }

    @Test
    @DisplayName("일부만 이동하면 이동한 자동차가 우승")
    void winners_single() {
        Cars cars = Cars.from(java.util.List.of("a","b"));
        cars.moveAll(new AlwaysMove(), () -> 9);  // a:1, b:1
        cars.moveAll(new AlwaysStop(), () -> 0);  // a:1, b:1 (정지 라운드)

        // a 한 번 더 전진(개별 이동 테스트): 숫자 9 전달로 확실히 전진
        cars.asList().getFirst().move(new AlwaysMove(), 9); // a:2

        assertThat(cars.winnerNames()).containsExactly("a");
    }
}
