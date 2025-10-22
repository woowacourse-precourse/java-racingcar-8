package racingcar.model;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class RacingTest {

    @Test
    void 시행횟수는_음수_불가() {
        int lastTurn = -5;

        assertThatThrownBy(() -> new Racing(lastTurn))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.INVALID_LAST_TURN.getMessage());
    }
}