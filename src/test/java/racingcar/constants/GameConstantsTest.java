package racingcar.constants;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GameConstantsTest {

    @Test
    @DisplayName("게임 상수들이 올바르게 설정되어 있다")
    void gameConstants() {
        // then
        assertThat(GameConstants.MOVING_THRESHOLD.getValue()).isEqualTo(4);
        assertThat(GameConstants.MIN_RANDOM_VALUE.getValue()).isEqualTo(0);
        assertThat(GameConstants.MAX_RANDOM_VALUE.getValue()).isEqualTo(9);
        assertThat(GameConstants.MAX_CAR_NAME_LENGTH.getValue()).isEqualTo(5);
    }
}
