package racingcar.domain;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class NameValidatorTest {

    @Test
    void 이름이_비어있으면_예외가_발생한다() {
        assertThatThrownBy(() -> NameValidator.validate(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이름이_5자를_초과하면_예외가_발생한다() {
        assertThatThrownBy(() -> NameValidator.validate("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이름에_허용되지_않는_문자가_포함되면_예외가_발생한다() {
        assertThatThrownBy(() -> NameValidator.validate("chae!"))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> NameValidator.validate("ch 1"))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> NameValidator.validate("채@"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
