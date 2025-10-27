package racingcar.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Validations 전체 검증 (JUnit5 + AssertJ)")
class ValidationsTest {

    @Nested
    @DisplayName("이름 목록 검증")
    class Names {

        @Test
        @DisplayName("빈 목록이면 예외")
        void emptyListThrows() {
            assertThatThrownBy(() -> Validations.validateNames(List.of()))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest
        @DisplayName("공백 이름이면 예외")
        @ValueSource(strings = {" ", "   ", "\t", "\n"})
        void blankNameThrows(String name) {
            assertThatThrownBy(() -> Validations.validateNames(List.of(name)))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest
        @DisplayName("6자 이상이면 예외")
        @ValueSource(strings = {"abcdef", "123456", "한글한글한글한"})
        void tooLongNameThrows(String name) {
            assertThatThrownBy(() -> Validations.validateNames(List.of(name)))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("중복 이름이면 예외")
        void duplicateNamesThrow() {
            assertThatThrownBy(() ->
                    Validations.validateNames(List.of("pobi", "woni", "pobi"))
            )
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("중복");
        }

        @Test
        @DisplayName("트리밍 후에도 중복이면 예외")
        void trimmedDuplicateThrows() {
            assertThatThrownBy(() ->
                    Validations.validateNames(List.of("pobi", " pobi "))
            )
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("중복");
        }

        @Test
        @DisplayName("정상 이름 리스트는 통과")
        void validNamesOk() {
            assertThatCode(() ->
                    Validations.validateNames(List.of("pobi", "woni", "jun"))
            ).doesNotThrowAnyException();
        }
    }

    @Nested
    @DisplayName("시도 횟수 검증")
    class Attempts {

        @ParameterizedTest(name = "[{index}] {0} → 예외")
        @ValueSource(ints = {0, -1, -10})
        void nonPositiveAttemptsThrow(int attempts) {
            assertThatThrownBy(() -> Validations.validateAttempts(attempts))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("양수는 통과")
        void positiveOk() {
            assertThatCode(() -> Validations.validateAttempts(3))
                    .doesNotThrowAnyException();
        }
    }
}
