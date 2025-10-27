package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class MovementRuleTest {

    @Test
    @DisplayName("0~3이면 전진 불가, 4~9이면 전진 가능")
    void canMove_threshold_is_4() {
        MovementRule rule = new DefaultMovementRule(); // 아직 없음 → 빨간 실패가 정상

        for (int n = 0; n <= 3; n++) {
            assertThat(rule.canMove(n)).as("n=" + n).isFalse();
        }
        for (int n = 4; n <= 9; n++) {
            assertThat(rule.canMove(n)).as("n=" + n).isTrue();
        }
    }
}
