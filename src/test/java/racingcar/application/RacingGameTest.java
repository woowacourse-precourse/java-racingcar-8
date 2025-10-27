package racingcar.application;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Cars;
import racingcar.domain.strategy.MoveStrategy;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {

    private static class AlwaysMove implements MoveStrategy {
        @Override public boolean movable(int n) { return true; } // 숫자 무시하고 항상 전진
    }

    @Test
    @DisplayName("attempts만큼 모든 자동차가 전진한다(AlwaysMove 전략)")
    void play_allMove() {
        Cars cars = Cars.from(java.util.List.of("a", "b", "c"));
        // RacingGame.play는 내부에서 Randoms를 쓰지만, 전략이 항상 true이므로 결정적으로 전진함
        new RacingGame().play(cars, 3, new AlwaysMove());
        cars.asList().forEach(car -> assertThat(car.position()).isEqualTo(3));
    }
}
