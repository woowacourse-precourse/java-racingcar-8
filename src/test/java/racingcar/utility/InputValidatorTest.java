package racingcar.utility;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class InputValidatorTest {

    @Test
    void 유효한_단일_이름은_예외를_발생시키지_않는다() {
        assertThatCode(() -> InputValidator.validateNames("abcde"))
                .doesNotThrowAnyException();
    }

    @Test
    void 유효한_여러_이름은_예외를_발생시키지_않는다() {
        assertThatCode(() -> InputValidator.validateNames("pobi,woni,jun"))
                .doesNotThrowAnyException();
    }

    @Test
    void 잘못된_구분자는_예외를_발생시킨다() {
        assertThatThrownBy(() -> InputValidator.validateNames("pobi;woni;jun"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 길이를_초과하면_예외를_발생시킨다() {
        assertThatThrownBy(() -> InputValidator.validateNames("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 공백이_포함되면_예외를_발생시킨다() {
        assertThatThrownBy(() -> InputValidator.validateNames("po bi"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 빈_이름이_있으면_예외를_발생시킨다() {
        assertThatThrownBy(() -> InputValidator.validateNames("pobi,,jun"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 양수가_아니면_예외를_발생시킨다() {
        assertThatThrownBy(() -> InputValidator.validateTryCount("0"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 숫자가_아니면_예외를_발생시킨다() {
        assertThatThrownBy(() -> InputValidator.validateTryCount("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}