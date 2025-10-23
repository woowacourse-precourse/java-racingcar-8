package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.validator.InputValidator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {

    private InputValidator inputValidator = new InputValidator();

    @Test
    @DisplayName("시도 횟수를 정수로 변환한다")
    void validateAndParseRoundCount() {
        // given
        String input = "5";

        // when
        int result = inputValidator.validateAndParseRoundCount(input);

        // then
        assertThat(result).isEqualTo(5);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1.5", "", " ", "12a"})
    @DisplayName("시도 횟수가 숫자가 아니면 예외가 발생한다")
    void validateRoundCountWithInvalidFormat(String input) {
        // when & then
        assertThatThrownBy(() -> inputValidator.validateAndParseRoundCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-100"})
    @DisplayName("시도 횟수가 1보다 작으면 예외가 발생한다")
    void validateRoundCountWithNonPositive(String input) {
        // when & then
        assertThatThrownBy(() -> inputValidator.validateAndParseRoundCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상");
    }
}