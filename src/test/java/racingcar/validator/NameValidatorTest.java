package racingcar.validator;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class NameValidatorTest {

    @Test
    void 빈_문자열이면_예외() {
        assertThatThrownBy(() -> NameValidator.validate(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 길이_6자_이상이면_예외() {
        assertThatThrownBy(() -> NameValidator.validate("asdfasdf"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 길이_1에서_5자는_통과() {
        NameValidator.validate("a");
        NameValidator.validate("pobi");
        NameValidator.validate("apple");
    }

    @Test
    void 쉼표_분리_토큰이_빈값이면_예외() {
        assertThatThrownBy(() -> NameValidator.validateToken(" "))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
