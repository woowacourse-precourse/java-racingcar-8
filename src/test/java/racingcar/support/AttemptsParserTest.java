package racingcar.support;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class AttemptsParserTest {

    @Test
    @DisplayName("자연수(1 이상) 파싱 성공")
    void parseAttempts_ok() {
        assertThat(AttemptsParser.parseAttempts("5")).isEqualTo(5);
        assertThat(AttemptsParser.parseAttempts("  12  ")).isEqualTo(12);
    }

    @Test
    @DisplayName("0 또는 음수는 예외")
    void parseAttempts_notPositive() {
        assertThatThrownBy(() -> AttemptsParser.parseAttempts("0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AttemptsParser.parseAttempts("-3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("숫자가 아니면 예외")
    void parseAttempts_notNumber() {
        assertThatThrownBy(() -> AttemptsParser.parseAttempts("abc"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AttemptsParser.parseAttempts("3.14"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
