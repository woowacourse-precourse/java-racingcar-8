package racingcar.support;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositiveIntParserTest {

    @Test
    @DisplayName("양의 정수 문자열을 파싱한다")
    void parse_positive_integer() {
        assertEquals(5, PositiveIntParser.parse("5"));
        assertEquals(1, PositiveIntParser.parse("  1  "));
    }

    @Test
    @DisplayName("0 또는 음수면 예외")
    void parse_non_positive_throws() {
        assertThrows(IllegalArgumentException.class, () -> PositiveIntParser.parse("0"));
        assertThrows(IllegalArgumentException.class, () -> PositiveIntParser.parse("-3"));
    }

    @Test
    @DisplayName("정수가 아니면 예외")
    void parse_non_integer_throws() {
        assertThrows(IllegalArgumentException.class, () -> PositiveIntParser.parse("abc"));
        assertThrows(IllegalArgumentException.class, () -> PositiveIntParser.parse("5.5"));
        assertThrows(IllegalArgumentException.class, () -> PositiveIntParser.parse(""));     // empty
        assertThrows(IllegalArgumentException.class, () -> PositiveIntParser.parse("   "));  // blanks
    }

    @Test
    @DisplayName("null이면 예외")
    void parse_null_throws() {
        assertThrows(IllegalArgumentException.class, () -> PositiveIntParser.parse(null));
    }

    @Test
    @DisplayName("정수가 아닌 문자가 포함되면 예외 발생")
    void parse_nonNumeric_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> PositiveIntParser.parse("abc"));
    }
}
