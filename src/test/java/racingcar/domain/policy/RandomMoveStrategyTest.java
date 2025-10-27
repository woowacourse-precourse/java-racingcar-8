package racingcar.domain.policy;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

public class RandomMoveStrategyTest extends NsTest {

    @Test
    void 경계값_전진_테스트() {
        assertRandomNumberInRangeTest(() -> {
            RandomMoveStrategy strategy = new RandomMoveStrategy();
            boolean result = strategy.canMove(null);
            assertThat(result).isTrue();
        }, 4);
    }

    @Test
    void 미만값_멈춤_테스트() {
        assertRandomNumberInRangeTest(() -> {
            RandomMoveStrategy strategy = new RandomMoveStrategy();
            boolean result = strategy.canMove(null);
            assertThat(result).isFalse();
        }, 3);
    }

    @Override
    public void runMain() {
        // no-op
    }
}
