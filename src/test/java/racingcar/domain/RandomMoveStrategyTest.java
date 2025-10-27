package racingcar.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RandomMoveStrategyTest {

    @Test
    void 임계값_이상은_전진_미만은_정지() {
        assertRandomNumberInRangeTest(
                () -> {
                    RandomMoveStrategy strategy = new RandomMoveStrategy();
                    boolean first = strategy.movable();  // 4 → 전진
                    boolean second = strategy.movable(); // 3 → 정지
                    assertThat(first).isTrue();
                    assertThat(second).isFalse();
                },
                4, 3
        );
    }
}