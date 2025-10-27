package racingcar.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AttemptCountValidatorTest {

    @DisplayName("1 이상의 정수 문자열이면 통과")
    @Test
    void 정수이고_1이상이면_통과() {
        assertThatCode(() -> AttemptCountValidator.validate("5"))
                .doesNotThrowAnyException();
    }

    @DisplayName("숫자가 아니면 예외 발생")
    @Test
    void 숫자가_아니면_예외() {
        assertThatThrownBy(() -> AttemptCountValidator.validate("aaa"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("0 이하 숫자면 예외 발생")
    @ParameterizedTest
    @ValueSource(strings = {"0", "0.1", "-3", "-10"})
    void 정수지만_0이하면_예외(String input) {
        assertThatThrownBy(() -> AttemptCountValidator.validate(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}