package racingcar.domain.car;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;


import static org.assertj.core.api.Assertions.*;

class ThresholdMovePolicyTest {
    private static final MovePolicy MOVE_POLICY = new ThresholdMovePolicy();

    @ParameterizedTest
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    @DisplayName("4이상의 숫자일 경우 전진")
    void 자동차_전진(int n) {
        assertThat(MOVE_POLICY.canMove(n)).isTrue();
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    @DisplayName("3이하의 숫자일 경우 정지")
    void 자동차_정지(int n) {
        assertThat(MOVE_POLICY.canMove(n)).isFalse();
    }
}