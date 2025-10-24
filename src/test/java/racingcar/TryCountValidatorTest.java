package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.utils.TryCountValidator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class TryCountValidatorTest {

    @DisplayName("정상적인 시도 횟수 입력은 숫자로 변환되어 반환된다.")
    @ValueSource(strings = {"1", "10", "100"})
    @ParameterizedTest
    void validate_validCount_success(String input) {
        int count = TryCountValidator.validateAndConvert(input);

        assertThat(count).isPositive();
    }

    @DisplayName("숫자가 아닌 문자가 포함된 입력은 예외를 발생시킨다.")
    @ValueSource(strings = {"a", "10a", "pobi"})
    @ParameterizedTest
    void validate_notANumber_exceptionThrown(String input) {
        assertThatThrownBy(() -> TryCountValidator.validateAndConvert(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자여야 합니다");
    }

    @DisplayName("0 이하의 숫자를 입력하면 예외가 발생한다.")
    @ValueSource(strings = {"0", "-1", "-10"})
    @ParameterizedTest
    void validate_zeroOrNegativeCount_exceptionThrown(String input) {
        assertThatThrownBy(() -> TryCountValidator.validateAndConvert(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상의 양수여야 합니다");
    }

    @DisplayName("빈 문자열이나 공백을 입력하면 예외가 발생한다.")
    @ValueSource(strings = {"", " "})
    @ParameterizedTest
    void validate_emptyOrBlankInput_exceptionThrown(String input) {
        assertThatThrownBy(() -> TryCountValidator.validateAndConvert(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("문자열이 비어있거나 공백입니다.");
    }
}
