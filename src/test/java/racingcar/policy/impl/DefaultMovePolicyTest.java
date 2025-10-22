package racingcar.policy.impl;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DefaultMovePolicyTest {

    @Test
    @DisplayName("이동 조건이 4 이상일 때 true를 반환한다.")
    void should_return_true_when_value_is_4_or_greater() {
        DefaultMovePolicy movePolicy = new DefaultMovePolicy();
        assertTrue(movePolicy.canMove(4));
        assertTrue(movePolicy.canMove(5));
        assertTrue(movePolicy.canMove(10));
    }

    @Test
    @DisplayName("이동 조건이 3 이하일 때 false를 반환한다.")
    void should_return_false_when_value_is_3_or_less() {
        DefaultMovePolicy movePolicy = new DefaultMovePolicy();
        assertFalse(movePolicy.canMove(3));
        assertFalse(movePolicy.canMove(0));
        assertFalse(movePolicy.canMove(-1));
    }

}
