package racingcar.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class NumberParserTest {
    @Test
    @DisplayName("양의 정수 문자열을 파싱한다")
    void parse_positive_int() {
        assertThat(NumberParser.parsePositiveInt("1")).isEqualTo(1);
        assertThat(NumberParser.parsePositiveInt("  42 ")).isEqualTo(42);
    }

    @Test
    @DisplayName("0 이하이면 예외")
    void zero_or_negative_throws() {
        assertThatThrownBy(() -> NumberParser.parsePositiveInt("0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> NumberParser.parsePositiveInt("-3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("숫자가 아니면 예외")
    void non_number_throws() {
        assertThatThrownBy(() -> NumberParser.parsePositiveInt("abc"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> NumberParser.parsePositiveInt("1.5"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> NumberParser.parsePositiveInt(""))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> NumberParser.parsePositiveInt("   "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> NumberParser.parsePositiveInt(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("+, -, 소수점 등이 포함되면 예외 발생")
    void non_digit_symbol_throws() {
        assertThatThrownBy(() -> NumberParser.parsePositiveInt("+1"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> NumberParser.parsePositiveInt("-1"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> NumberParser.parsePositiveInt("1.0"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
