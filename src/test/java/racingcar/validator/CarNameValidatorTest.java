package racingcar.validator;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class CarNameValidatorTest {
    @Test
    void 정상적인_이름_검증() {
        assertThatCode(() -> CarNameValidator.validate("pobi"))
                .doesNotThrowAnyException();
    }

    @Test
    void 빈_문자열_입력시_예외_발생() {
        assertThatThrownBy(() -> CarNameValidator.validate(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이름이_5자_초과시_예외_발생() {
        assertThatThrownBy(() -> CarNameValidator.validate("pobiwoni"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이름이_정확히_5자는_통과() {
        assertThatCode(() -> CarNameValidator.validate("12345"))
                .doesNotThrowAnyException();
    }

    @Test
    void 중복된_이름_입력시_예외_발생() {
        String[] names = {"pobi", "woni", "pobi"};

        assertThatThrownBy(() -> CarNameValidator.validateAll(names))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 모든_이름이_유효하고_중복_없으면_통과() {
        String[] names = {"pobi", "woni", "jun"};

        assertThatCode(() -> CarNameValidator.validateAll(names))
                .doesNotThrowAnyException();
    }

    @Test
    void 여러_이름_중_하나라도_빈_문자열이면_예외() {
        String[] names = {"pobi", "", "jun"};

        assertThatThrownBy(() -> CarNameValidator.validateAll(names))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 여러_이름_중_하나라도_5자_초과면_예외() {
        String[] names = {"pobi", "woniwoniwoni", "jun"};

        assertThatThrownBy(() -> CarNameValidator.validateAll(names))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
