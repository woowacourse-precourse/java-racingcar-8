package racingcar.validation;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class TryCountValidatorTest {

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" "})
    @DisplayName("빈 입력이면 예외(EMPTY_INPUT)")
    void empty(String input) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> TryCountValidator.validate(input))
                .withMessageContaining("입력값이 비어있습니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "123a"})
    @DisplayName("숫자가 아니면 예외(NOT_NUMERIC_INPUT)")
    void notNumeric(String input) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> TryCountValidator.validate(input))
                .withMessageContaining("숫자만");
    }

    @ParameterizedTest
    @ValueSource(strings = {"2147483648", "9999999999999999"})
    @DisplayName("정수 범위 초과면 예외(INTEGER_OVERFLOW)")
    void overflow(String input) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> TryCountValidator.validate(input))
                .withMessageContaining("정수의 최댓값을 초과");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1"})
    @DisplayName("0 이하이면 예외(NOT_POSITIVE)")
    void notPositive(String input) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> TryCountValidator.validate(input))
                .withMessageContaining("0보다 큰");
    }

    @ParameterizedTest
    @ValueSource(strings = {"5", "55", "555"})
    @DisplayName("정상 입력은 통과")
    void ok(String input) {
        assertThatCode(() -> TryCountValidator.validate(input))
                .doesNotThrowAnyException();
    }
}
