package racingcar.domain.car;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class ThresholdMovePolicyTest {
    private static final MovePolicy MOVE_POLICY = new ThresholdMovePolicy();
    @Test
    @DisplayName("전진")
    void 자동차_전진() {
        // give
        List<Integer> moveAble = List.of(4, 5, 6, 7, 8, 9);

        // when
        List<Boolean> moveInfo = moveAble.stream()
                .map(MOVE_POLICY::canMove)
                .toList();

        // then
        assertThat(moveInfo).isEqualTo(List.of(true, true, true, true, true, true));
    }

    @Test
    @DisplayName("멈춤")
    void 자동차_정지() {
        // give
        List<Integer> moveDisable = List.of(0, 1, 2, 3);

        // when
        List<Boolean> stopInfo = moveDisable.stream()
                .map(MOVE_POLICY::canMove)
                .toList();

        // then
        assertThat(stopInfo).isEqualTo(List.of(false, false, false, false));
    }



}