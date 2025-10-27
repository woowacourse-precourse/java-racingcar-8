package racingcar.support;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AttemptParserTest {

    @Test
    @DisplayName("양의 정수만 허용")
    void parsePositiveInt_ok() {
        assertThat(AttemptParser.parsePositiveInt("1")).isEqualTo(1);
        assertThat(AttemptParser.parsePositiveInt(" 5 ")).isEqualTo(5);
    }

    @Test
    @DisplayName("0, 음수는 예외")
    void parsePositiveInt_nonPositive() {
        assertThatThrownBy(() -> AttemptParser.parsePositiveInt("0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AttemptParser.parsePositiveInt("-3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("정수가 아니면 예외")
    void parsePositiveInt_notInteger() {
        assertThatThrownBy(() -> AttemptParser.parsePositiveInt("a"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("null 입력은 예외")
    void parsePositiveInt_null() {
        assertThatThrownBy(() -> AttemptParser.parsePositiveInt(null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
