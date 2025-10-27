package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class AttemptParserTest {

    @Test
    @DisplayName("정상 입력: 양의 정수(1 이상)만 허용")
    void parse_ok_positive_integer() {
        assertThat(AttemptParser.parseAttempts("3")).isEqualTo(3);
        assertThat(AttemptParser.parseAttempts("  7  ")).isEqualTo(7);
    }

    @Test
    @DisplayName("0 이하이거나 숫자가 아니면 예외")
    void parse_fail_invalid_inputs() {
        assertThatThrownBy(() -> AttemptParser.parseAttempts("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");

        assertThatThrownBy(() -> AttemptParser.parseAttempts("-2"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");

        assertThatThrownBy(() -> AttemptParser.parseAttempts("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");

        assertThatThrownBy(() -> AttemptParser.parseAttempts("   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}
