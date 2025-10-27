package racingcar.validator;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.exception.RacingcarException.NOT_INTEGER_INPUT;

class NumberValidatorTest {

    @Test
    void 숫자_문자열이면_통과한다() {
        String input = "123";

        assertThatCode(() -> NumberValidator.requireNumber(input))
                .doesNotThrowAnyException();
    }

    @Test
    void 숫자가_아닌_문자열이면_예외가_발생한다() {
        String input = "abc";

        assertThatThrownBy(() -> NumberValidator.requireNumber(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(NOT_INTEGER_INPUT.getMessage());
    }

    @Test
    void 값이_최솟값보다_크면_통과한다() {
        assertThatCode(() -> NumberValidator.requireGreaterThan(5, 3, "error"))
                .doesNotThrowAnyException();
    }

    @Test
    void 값이_최솟값과_같거나_작으면_예외가_발생한다() {
        String errorMessage = "최솟값보다 커야 합니다.";

        assertThatThrownBy(() -> NumberValidator.requireGreaterThan(3, 3, errorMessage))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(errorMessage);

        assertThatThrownBy(() -> NumberValidator.requireGreaterThan(2, 3, errorMessage))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(errorMessage);
    }

    @Test
    void 값이_최대값을_초과하면_예외가_발생한다() {
        String errorMessage = "최대값을 초과했습니다.";

        assertThatThrownBy(() -> NumberValidator.requireNotExceed(6, 5, errorMessage))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(errorMessage);
    }

    @Test
    void 값이_최대값과_같거나_작으면_통과한다() {
        assertThatCode(() -> NumberValidator.requireNotExceed(5, 5, "error"))
                .doesNotThrowAnyException();
    }
}
