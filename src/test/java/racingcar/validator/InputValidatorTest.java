package racingcar.validator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputValidatorTest {
    @Test
    @DisplayName("빈 문자열이 아니면 통과한다")
    void checkEmpty_success() {
        InputValidator validator = InputValidator.of("123").checkEmpty();

        assertThat(validator.getValue()).isEqualTo("123");
    }

    @Test
    @DisplayName("빈 문자열이면 예외가 발생한다")
    void checkEmpty_throwsException_whenEmpty() {
        assertThatThrownBy(() -> InputValidator.of("").checkEmpty()).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("숫자 형태의 문자열이면 통과한다")
    void checkNumeric_success() {
        InputValidator validator = InputValidator.of("123").checkNumeric();

        assertThat(validator.getValue()).isEqualTo("123");
        assertThat(validator.asInt()).isEqualTo(123);
    }

    @Test
    @DisplayName("숫자가 아닌 문자열이면 예외가 발생한다")
    void checkNumeric_throwsException_whenNotNumeric() {
        assertThatThrownBy(() -> InputValidator.of("abc").checkNumeric()).isInstanceOf(IllegalArgumentException.class);
    }
}