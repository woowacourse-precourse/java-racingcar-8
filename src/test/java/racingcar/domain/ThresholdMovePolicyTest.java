package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ThresholdMovePolicyTest {

    @Test
    @DisplayName("임계값 4: 0~3은 전진 불가, 4~9는 전진 가능하다")
    void defaultThresholdIsFour() {
        MovePolicy policy = new ThresholdMovePolicy();
        // 0~3: false
        assertThat(policy.canMove(0)).isFalse();
        assertThat(policy.canMove(1)).isFalse();
        assertThat(policy.canMove(2)).isFalse();
        assertThat(policy.canMove(3)).isFalse();

        // 4~9: true
        assertThat(policy.canMove(4)).isTrue();
        assertThat(policy.canMove(5)).isTrue();
        assertThat(policy.canMove(6)).isTrue();
        assertThat(policy.canMove(7)).isTrue();
        assertThat(policy.canMove(8)).isTrue();
        assertThat(policy.canMove(9)).isTrue();
    }
}
