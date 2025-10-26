package racingcar.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TryCountValidatorTest {

    @Test
    @DisplayName("정상적인 숫자 입력 시 예외가 발생하지 않는다")
    void validInput() {
        assertThatCode(() ->
                TryCountValidator.validate("5")
        ).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("비어 있는 입력은 예외를 발생시킨다")
    void emptyInput_throwsException() {
        assertThatThrownBy(() ->
                TryCountValidator.validate("")
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어 있습니다");
    }

    @Test
    @DisplayName("공백만 입력한 경우 예외를 발생시킨다")
    void blankInput_throwsException() {
        assertThatThrownBy(() ->
                TryCountValidator.validate("   ")
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어 있습니다");
    }

    @Test
    @DisplayName("숫자가 아닌 입력은 예외를 발생시킨다")
    void nonNumericInput_throwsException() {
        assertThatThrownBy(() ->
                TryCountValidator.validate("abc")
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자만 입력해야");
    }

    @Test
    @DisplayName("0 이하의 입력은 예외를 발생시킨다")
    void zeroOrNegative_throwsException() {
        assertThatThrownBy(() ->
                TryCountValidator.validate("0")
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상이어야");
    }
}
