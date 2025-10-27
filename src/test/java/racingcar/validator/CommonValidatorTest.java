package racingcar.validator;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CommonValidatorTest {

    @Test
    void 객체가_null이면_예외가_발생한다() {
        Object input = null;
        String errorMessage = "객체가 존재해야 합니다.";

        assertThatThrownBy(() -> CommonValidator.requireNonNull(input, errorMessage))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(errorMessage);
    }

    @Test
    void 객체가_null이_아니면_통과한다() {
        String input = "value";

        assertThatCode(() -> CommonValidator.requireNonNull(input, "error"))
                .doesNotThrowAnyException();
    }

    @Test
    void 리스트가_null이면_예외가_발생한다() {
        List<Object> input = null;
        String errorMessage = "리스트가 비어있습니다.";

        assertThatThrownBy(() -> CommonValidator.requireNonEmptyList(input, errorMessage))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(errorMessage);
    }

    @Test
    void 리스트가_비어있으면_예외가_발생한다() {
        List<Object> input = List.of();
        String errorMessage = "리스트가 비어있습니다.";

        assertThatThrownBy(() -> CommonValidator.requireNonEmptyList(input, errorMessage))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(errorMessage);
    }

    @Test
    void 리스트가_비어있지_않으면_통과한다() {
        List<Integer> input = List.of(1);

        assertThatCode(() -> CommonValidator.requireNonEmptyList(input, "error"))
                .doesNotThrowAnyException();
    }
}
