package racingcar.application;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Cars;
import racingcar.domain.strategy.MoveStrategy;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {

    private static class AlwaysMove implements MoveStrategy { public boolean movable() { return true; } }

    @Test
    @DisplayName("attempts만큼 모든 자동차가 전진한다(AlwaysMove 전략)")
    void play_allMove() {
        Cars cars = Cars.from(java.util.List.of("a", "b", "c"));
        new RacingGame().play(cars, 3, new AlwaysMove());
        // 모든 차가 3칸씩 이동했는지
        cars.asList().forEach(car -> assertThat(car.position()).isEqualTo(3));
    }
}
