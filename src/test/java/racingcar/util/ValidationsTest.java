package racingcar.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Validations 테스트")
class ValidationsTest {

    @Nested
    @DisplayName("이름 목록 검증")
    class NamesValidation {

        @Test
        @DisplayName("빈 리스트면 예외")
        void emptyListThrows() {
            assertThatThrownBy(() -> Validations.validateNames(List.of()))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("이름");
        }

        @ParameterizedTest(name = "[{index}] 공백 이름: \"{0}\" → 예외")
        @ValueSource(strings = {" ", "   ", "\t", "\n"})
        void blankNameThrows(String name) {
            assertThatThrownBy(() -> Validations.validateNames(List.of(name)))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("공백");
        }

        @ParameterizedTest(name = "[{index}] 6자 이상: \"{0}\" → 예외")
        @ValueSource(strings = {"abcdef", "123456", "한글한글한글한"}) // 6자 이상 케이스
        void tooLongNameThrows(String name) {
            assertThatThrownBy(() -> Validations.validateNames(List.of(name)))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("5자");
        }

        @Test
        @DisplayName("정상 이름 리스트는 예외 없음 (트리밍 포함)")
        void validNamesOk() {
            assertThatCode(() -> Validations.validateNames(List.of("pobi", " jun ", "woni")))
                    .doesNotThrowAnyException();
        }
    }

    @Nested
    @DisplayName("시도횟수 검증")
    class AttemptsValidation {

        @ParameterizedTest(name = "[{index}] 시도횟수 {0} → 예외")
        @ValueSource(ints = {0, -1, -10})
        void nonPositiveAttemptsThrow(int attempts) {
            assertThatThrownBy(() -> Validations.validateAttempts(attempts))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("시도");
        }

        @Test
        @DisplayName("양의 시도횟수는 예외 없음")
        void positiveAttemptsOk() {
            assertThatCode(() -> Validations.validateAttempts(3))
                    .doesNotThrowAnyException();
        }
    }
}
