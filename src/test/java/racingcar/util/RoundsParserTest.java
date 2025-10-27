package racingcar.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class RoundsParserTest {

    @Nested
    @DisplayName("정상 케이스")
    class ValidCases {
        @Test
        @DisplayName("정상 정수")
        void normal() {
            int n = RoundsParser.parseAndValidate("5");
            assertThat(n).isEqualTo(5);
        }

        @Test
        @DisplayName("앞/뒤 공백 허용")
        void trim() {
            int n = RoundsParser.parseAndValidate("   7  ");
            assertThat(n).isEqualTo(7);
        }

        @Test
        @DisplayName("선행 0 허용(정수 의미 변함 없음)")
        void leadingZero() {
            int n = RoundsParser.parseAndValidate("007");
            assertThat(n).isEqualTo(7);
        }
    }

    @Nested
    @DisplayName("예외 케이스")
    class InvalidCases {

        @Test
        @DisplayName("null/빈 문자열")
        void nullOrEmpty() {
            assertThatThrownBy(() -> RoundsParser.parseAndValidate(null))
                    .isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> RoundsParser.parseAndValidate(""))
                    .isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> RoundsParser.parseAndValidate("   "))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest(name = "정수 형식 아님: \"{0}\"")
        @ValueSource(strings = {"-1", "+3", "1.5", "1e3", "abc", "3a", "a3"})
        void notIntegerFormat(String raw) {
            assertThatThrownBy(() -> RoundsParser.parseAndValidate(raw))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest(name = "1 미만: \"{0}\"")
        @ValueSource(strings = {"0"})
        void lessThanOne(String raw) {
            assertThatThrownBy(() -> RoundsParser.parseAndValidate(raw))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}
