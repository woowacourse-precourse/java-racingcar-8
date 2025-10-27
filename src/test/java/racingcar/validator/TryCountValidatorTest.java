package racingcar.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("TryCountValidator")
class TryCountValidatorTest {

    @Nested
    @DisplayName("validateAndParseTryCount method")
    class ValidateAndParseTryCountMethodTest {

        @Test
        @DisplayName("Returns parsed number for valid numeric input")
        void validateAndParseTryCount_shouldReturnParsedNumber_forValidNumericInput() {
            String input = "5";
            int result = TryCountValidator.validateAndParseTryCount(input);

            assertThat(result).isEqualTo(5);
        }

        @DisplayName("Trims whitespace from input")
        void validateAndParseTryCount_shouldTrimWhitespace_fromInput() {
            String input = "  10 ";
            int result = TryCountValidator.validateAndParseTryCount(input);

            assertThat(result).isEqualTo(10);
        }
    }

    @Nested
    @DisplayName("Empty input validation")
    class EmptyInputValidationTest {

        @Test
        @DisplayName("Throws exception for empty string")
        void validateAndParseTryCount_shouldThrowException_forEmptyString() {
            String input = "";

            assertThatThrownBy(() -> TryCountValidator.validateAndParseTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수를 입력해주세요.");
        }

        @Test
        @DisplayName("Throws exception for null input")
        void validateAndParseTryCount_shouldThrowException_forNullInput() {
            String input = null;

            assertThatThrownBy(() -> TryCountValidator.validateAndParseTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수를 입력해주세요.");
        }

        @Test
        @DisplayName("Throws exception for whitespace only input")
        void validateAndParseTryCount_shouldThrowException_forWhitespaceOnlyInput() {
            String input = "   ";

            assertThatThrownBy(() -> TryCountValidator.validateAndParseTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수를 입력해주세요.");
        }
    }

    @Nested
    @DisplayName("Numeric format validation")
    class NumericFormatValidationTest {

        @Test
        @DisplayName("Throws exception for non-numeric input")
        void validateAndParseTryCount_shouldThrowException_forNonNumericInput() {
            String input = "abc";

            assertThatThrownBy(() -> TryCountValidator.validateAndParseTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 숫자여야 합니다. (입력: 'abc')");
        }

        @Test
        @DisplayName("Throws exception for alphanumeric input")
        void validateAndParseTryCount_shouldThrowException_forAlphanumericInput() {
            String input = "5abc";

            assertThatThrownBy(() -> TryCountValidator.validateAndParseTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 숫자여야 합니다. (입력: '5abc')");
        }

        @Test
    @DisplayName("Throws exception for special characters input")
        void validateAndParseTryCount_shouldThrowException_forSpecialCharactersInput() {
            String input = "5!";

            assertThatThrownBy(() -> TryCountValidator.validateAndParseTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 숫자여야 합니다. (입력: '5!')");
        }
    }

    @Nested
    @DisplayName("Range validation")
    class RangeValidationTest {

        @Test
        @DisplayName("Accepts minimum value of 1")
        void validateAndParseTryCount_shouldAcceptMinValue_ofOne() {
            String input = "1";
            int result = TryCountValidator.validateAndParseTryCount(input);

            assertThat(result).isEqualTo(1);
        }

        @Test
        @DisplayName("Accepts maximum value of 100")
        void validateAndParseTryCount_shouldAcceptMaxValue_ofOneHundred() {
            String input = "100";
            int result = TryCountValidator.validateAndParseTryCount(input);

            assertThat(result).isEqualTo(100);
        }

        @Test
        @DisplayName("Throws exception for zero")
        void validateAndParseTryCount_shouldThrowException_forZero() {
            String input = "0";

            assertThatThrownBy(() -> TryCountValidator.validateAndParseTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 1에서 100 사이여야 합니다. (입력: 0)");
        }

        @Test
        @DisplayName("Throws exception for negative numbers")
        void validateAndParseTryCount_shouldThrowException_forNegativeNumbers() {
            String input = "-5";

            assertThatThrownBy(() -> TryCountValidator.validateAndParseTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 1에서 100 사이여야 합니다. (입력: -5)");
        }

        @Test
        @DisplayName("Throws exception for over maximum")
        void validateAndParseTryCount_shouldThrowException_forOverMaximum() {
            String input = "101";

            assertThatThrownBy(() -> TryCountValidator.validateAndParseTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 1에서 100 사이여야 합니다. (입력: 101)");
        }
    }
}