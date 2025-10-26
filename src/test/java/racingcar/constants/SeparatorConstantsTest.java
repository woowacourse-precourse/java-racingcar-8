package racingcar.constants;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SeparatorConstantsTest {

    @Test
    @DisplayName("구분자 상수들이 올바르게 설정되어 있다")
    void separatorConstants() {
        // then
        assertThat(SeparatorConstants.CAR_NAME_SEPARATOR.getSeparator()).isEqualTo(",");
    }
}
