package racingcar.game;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Cars;
import racingcar.domain.strategy.MoveStrategy;

class RacingGameTest {

    private static class Always implements MoveStrategy {
        private final boolean value;
        Always(boolean v) { this.value = v; }
        public boolean movable() { return value; }
    }

    @Test
    @DisplayName("항상 전진 전략으로 attempts만큼 전진")
    void race_alwaysMove() {
        Cars cars = Cars.fromNames(List.of("pobi", "jun"));
        RacingGame game = new RacingGame(cars, new Always(true));
        game.race(3, round -> {});

        assertThat(game.winners()).containsExactly("jun", "pobi"); // 동점 정렬
    }

    @Test
    @DisplayName("항상 정지 전략이면 0칸, 전부 우승(=동점)")
    void race_neverMove() {
        Cars cars = Cars.fromNames(List.of("a", "b", "c"));
        RacingGame game = new RacingGame(cars, new Always(false));
        game.race(5, round -> {});

        assertThat(game.winners()).containsExactly("a", "b", "c");
    }
}