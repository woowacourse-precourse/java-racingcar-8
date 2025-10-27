package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class MovePolicyTest {

    @Test
    @DisplayName("3 이하면 정지")
    void stop_when_less_than_threshold() {
        MovePolicy policy = new DefaultMovePolicy();
        assertThat(policy.canMove(3)).isFalse();
        assertThat(policy.canMove(0)).isFalse();
    }

    @Test
    @DisplayName("4 이상이면 전진")
    void move_when_greater_or_equal_threshold() {
        MovePolicy policy = new DefaultMovePolicy();
        assertThat(policy.canMove(4)).isTrue();
        assertThat(policy.canMove(9)).isTrue();
    }
}
