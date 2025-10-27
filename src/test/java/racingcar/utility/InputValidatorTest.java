package racingcar.utility;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class InputValidatorTest {

    @Test
    void 유효한_단일_이름은_예외가_발생하지_않아야_한다() {
        assertThatCode(() -> InputValidator.validateCarNames("abcde"))
                .doesNotThrowAnyException();
    }

    @Test
    void 유효한_쉼표_구분_이름_목록은_예외가_발생하지_않아야_한다() {
        assertThatCode(() -> InputValidator.validateCarNames("pobi,woni,jun"))
                .doesNotThrowAnyException();
    }

    @Test
    void 이름에_쉼표가_아닌_다른_구분자_사용시_예외가_발생해야_한다() {
        assertThatThrownBy(() -> InputValidator.validateCarNames("pobi;woni;jun"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이름이_최대_길이를_초과하면_예외가_발생해야_한다() {
        assertThatThrownBy(() -> InputValidator.validateCarNames("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이름_중간에_공백이_포함되면_예외가_발생해야_한다() {
        assertThatThrownBy(() -> InputValidator.validateCarNames("po bi"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 쉼표_사이에_빈_문자열이_있으면_예외가_발생해야_한다() {
        assertThatThrownBy(() -> InputValidator.validateCarNames("pobi,,jun"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도_횟수가_양수가_아니면_예외가_발생해야_한다() {
        assertThatThrownBy(() -> InputValidator.validateTotalRounds("0"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도_횟수가_숫자_형식이_아니면_예외가_발생해야_한다() {
        assertThatThrownBy(() -> InputValidator.validateTotalRounds("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}