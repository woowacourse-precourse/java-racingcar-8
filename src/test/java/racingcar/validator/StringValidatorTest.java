package racingcar.validator;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.exception.RacingcarException.BLANK_INPUT;

class StringValidatorTest {

    @Test
    void 공백이_아닌_문자열은_통과한다() {
        String input = "value";

        assertThatCode(() -> StringValidator.requireNonBlank(input))
                .doesNotThrowAnyException();
    }

    @Test
    void 공백인_문자열은_예외가_발생한다() {
        String input = " ";

        assertThatThrownBy(() -> StringValidator.requireNonBlank(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(BLANK_INPUT.getMessage());
    }

    @Test
    void null인_문자열은_예외가_발생한다() {
        String input = null;

        assertThatThrownBy(() -> StringValidator.requireNonBlank(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(BLANK_INPUT.getMessage());
    }

    @Test
    void 공백인_문자열에는_커스텀_메시지로_예외가_발생한다() {
        String input = "";
        String errorMessage = "값이 비어있습니다.";

        assertThatThrownBy(() -> StringValidator.requireNonBlank(input, errorMessage))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(errorMessage);
    }

    @Test
    void 공백이_아닌_문자열이면_커스텀_메서드도_통과한다() {
        String input = "value";
        assertThatCode(() -> StringValidator.requireNonBlank(input, "error"))
                .doesNotThrowAnyException();
    }
}
