package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.strategy.MoveStrategy;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    private static class AlwaysMove implements MoveStrategy {
        @Override public boolean movable(int n) { return true; }
    }
    private static class AlwaysStop implements MoveStrategy {
        @Override public boolean movable(int n) { return false; }
    }

    @Test
    @DisplayName("전략이 true를 반환하면 위치가 1 증가한다")
    void move_whenStrategyTrue() {
        Car car = new Car("pobi");
        car.move(new AlwaysMove(), 9); // 9 전달 → 전진 의도 명확
        assertThat(car.position()).isEqualTo(1);
    }

    @Test
    @DisplayName("전략이 false를 반환하면 위치가 증가하지 않는다")
    void move_whenStrategyFalse() {
        Car car = new Car("woni");
        car.move(new AlwaysStop(), 0); // 0 전달 → 정지 의도 명확
        assertThat(car.position()).isEqualTo(0);
    }
}
