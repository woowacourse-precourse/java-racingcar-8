package racingcar.validator;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class CarNameValidatorTest {

    @Test
    void 중복된_이름_예외_발생() {
        String[] names = {"pobi", "woni", "pobi"};

        assertThatThrownBy(() -> CarNameValidator.validate(names))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 빈_문자열_예외_발생() {
        String[] names = {"pobi", "", "jun"};

        assertThatThrownBy(() -> CarNameValidator.validate(names))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 다섯_글자_초과면_예외() {
        String[] names = {"pobi", "woniwoniwoni", "jun"};

        assertThatThrownBy(() -> CarNameValidator.validate(names))
                .isInstanceOf(IllegalArgumentException.class);
    }
}