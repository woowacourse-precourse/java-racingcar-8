package racingcar.validator;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class RoundCountValidatorTest {

    @Test
    void 숫자가_아닌_값_입력시_예외_발생() {
        assertThatThrownBy(() -> RoundCountValidator.validate("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 음수_입력시_예외_발생() {
        assertThatThrownBy(() -> RoundCountValidator.validate("-5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ZERO_입력시_예외_발생() {
        assertThatThrownBy(() -> RoundCountValidator.validate("0"))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    void 여려_숫자_입력시_예외_발생() {
        assertThatThrownBy(() -> RoundCountValidator.validate("5 3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 빈_문자열_입력시_예외_발생() {
        assertThatThrownBy(() -> RoundCountValidator.validate(""))
                .isInstanceOf(IllegalArgumentException.class);
    }
}