package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class AttemptsParsingTest {

    private final RacingGameService service = new RacingGameServiceImpl();

    @Nested
    @DisplayName("정상 케이스")
    class ValidCases {

        @Test
        @DisplayName("양의 정수는 허용한다 (예: 1, 5)")
        void positiveIntegers() {
            assertThat(service.parseAttempts("1")).isEqualTo(1);
            assertThat(service.parseAttempts("5")).isEqualTo(5);
        }

        @Test
        @DisplayName("앞뒤 공백은 허용하고 트림한다 (예: ' 7 ')")
        void trimsSpaces() {
            assertThat(service.parseAttempts("  7  ")).isEqualTo(7);
        }
    }

    @Nested
    @DisplayName("비정상 케이스")
    class InvalidCases {

        @ParameterizedTest(name = "[{index}] 입력=\"{0}\" → IllegalArgumentException")
        @ValueSource(strings = {
                "", "   ",      // 빈 입력/공백만
                "0", "-1",      // 0 또는 음수
                "abc", "1.2"    // 숫자 아님, 소수
        })
        @DisplayName("양의 정수가 아니면 예외")
        void notPositiveInteger(final String input) {
            assertThatThrownBy(() -> service.parseAttempts(input))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}
