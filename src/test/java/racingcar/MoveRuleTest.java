package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.MoveRule;

import static org.assertj.core.api.Assertions.*;

class MoveRuleTest {

    @Test
    @DisplayName("숫자가 4 이상이면 전진 가능(true)을 반환한다")
    void shouldMoveWhenNumberIsGreaterOrEqualTo4() {
        MoveRule rule = new MoveRule();

        assertThat(rule.canMove(4)).isTrue();
        assertThat(rule.canMove(5)).isTrue();
        assertThat(rule.canMove(9)).isTrue();
    }

    @Test
    @DisplayName("숫자가 3 이하이면 전진 불가(false)를 반환한다")
    void shouldNotMoveWhenNumberIsLessThan4() {
        MoveRule rule = new MoveRule();

        assertThat(rule.canMove(3)).isFalse();
        assertThat(rule.canMove(2)).isFalse();
        assertThat(rule.canMove(0)).isFalse();
    }

    @Test
    @DisplayName("경계값 4에서만 true로 전환되는지 확인한다")
    void boundaryCheck() {
        MoveRule rule = new MoveRule();

        assertThat(rule.canMove(3)).isFalse();
        assertThat(rule.canMove(4)).isTrue();
    }
}
