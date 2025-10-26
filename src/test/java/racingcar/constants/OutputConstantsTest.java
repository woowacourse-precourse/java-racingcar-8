package racingcar.constants;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class OutputConstantsTest {

    @Test
    @DisplayName("출력 관련 상수들이 올바르게 설정되어 있다")
    void outputConstants() {
        // then
        assertThat(OutputConstants.POSITION_MARK.getValue()).isEqualTo("-");
        assertThat(OutputConstants.CAR_STATUS_SEPARATOR.getValue()).isEqualTo(" : ");
        assertThat(OutputConstants.WINNER_SEPARATOR.getValue()).isEqualTo(", ");
    }
}
