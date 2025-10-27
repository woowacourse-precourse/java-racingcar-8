package racingcar.util;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class InputValidatorTest {

    @Test
    void 시도_횟수가_숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validateTryCount("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자여야 합니다");
    }

    @Test
    void 시도_횟수가_0이하면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validateTryCount("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상이어야 합니다");
    }

    @Test
    void 자동차_이름이_공백이면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validateCarNamesInput("pobi,,jun"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백일 수 없습니다");
    }
}