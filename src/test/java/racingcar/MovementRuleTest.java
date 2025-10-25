package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.domain.rule.CarMovementRule;
import racingcar.domain.rule.MovementRule;

import static org.assertj.core.api.Assertions.*;

@DisplayName("이동 규칙(MovementRule) 경계 테스트")
public class MovementRuleTest {
    @ParameterizedTest
    @DisplayName("임계값 미만이면 전진하지 않는다")
    @ValueSource(ints = {0, 1, 2, 3})
    void doesNotMoveBelowThreshold(int n) {
        MovementRule movementRule = new CarMovementRule(4);
        assertThat(movementRule.canMove(n)).isEqualTo(false);
    }

    @ParameterizedTest
    @DisplayName("임계값 이상이면 전진한다")
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    void movesAtOrAboveThreshold(int n) {
        MovementRule movementRule = new CarMovementRule(4);
        assertThat(movementRule.canMove(n)).isEqualTo(true);
    }

}
