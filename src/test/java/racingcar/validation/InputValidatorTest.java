package racingcar.validation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class InputValidatorTest {

    private final InputValidator validator = new InputValidator();

    @Nested
    @DisplayName("자동차 이름 입력 검증")
    class ValidateCarNamesTest {

        @ParameterizedTest
        @NullSource
        @EmptySource
        @ValueSource(strings = {" ", "   "})
        @DisplayName("입력이 null, 빈 문자열, 공백이면 예외가 발생해야 한다")
        void shouldThrowExceptionWhenCarNameIsNullOrBlank(String invalidName) {
            // when & then
            assertThatThrownBy(() -> validator.validateCarNames(invalidName))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("콤마만 입력된 경우(이름이 비어 있는 경우) 예외가 발생해야 한다")
        void shouldThrowExceptionWhenAllNamesAreEmpty() {
            // given
            String input = ",, ,  ";

            // when & then
            assertThatThrownBy(() -> validator.validateCarNames(input))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("콤마로 구분된 자동차 이름을 정상적으로 분리해야 한다")
        void shouldSplitCarNamesByComma() {
            // given
            String input = "pobi,crong,honux";

            // when
            List<String> result = validator.validateCarNames(input);

            // then
            assertThat(result)
                    .containsExactly("pobi", "crong", "honux");
        }

        @Test
        @DisplayName("자동차 이름 사이에 공백이 있어도 trim() 되어야 한다")
        void shouldTrimCarNames() {
            // given
            String input = "  pobi  ,  crong ,  honux  ";

            // when
            List<String> result = validator.validateCarNames(input);

            // then
            assertThat(result)
                    .containsExactly("pobi", "crong", "honux");
        }
    }

    @Nested
    @DisplayName("시도 횟수 입력 검증")
    class ValidateTryCountTest {

        @ParameterizedTest
        @NullSource
        @EmptySource
        @ValueSource(strings = {" ", "   ", "abc", "1a"})
        @DisplayName("숫자가 아닌 입력이면 예외가 발생해야 한다")
        void shouldThrowExceptionWhenInputIsNotNumeric(String invalidInput) {
            // when & then
            assertThatThrownBy(() -> validator.validateTryCount(invalidInput))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest
        @ValueSource(strings = {"-3", "3.14", "1.0"})
        @DisplayName("0 이상의 정수가 아닌 입력이면 예외가 발생해야 한다")
        void shouldThrowExceptionWhenInputIsNotNaturalNumber(String invalidInput) {
            // when & then
            assertThatThrownBy(() -> validator.validateTryCount(invalidInput))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("정상적인 입력이면 해당 정수가 반환되어야 한다")
        void shouldReturnParsedIntegerWhenValidInput() {
            // given
            String input = "5";

            // when
            int result = validator.validateTryCount(input);

            // then
            assertThat(result)
                    .isEqualTo(5);
        }

        @Test
        @DisplayName("입력한 숫자가 Integer 범위를 초과하면 예외가 발생해야 한다")
        void shouldThrowExceptionWhenNumberTooLarge() {
            // given
            String input = "9999999999999999999999999";

            // when & then
            assertThatThrownBy(() -> validator.validateTryCount(input))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}
