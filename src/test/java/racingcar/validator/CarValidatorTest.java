package racingcar.validator;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarValidatorTest {
    @Test
    void carNameValid() {
        CarValidator.validateName("pobi");
    }

    @Test
    void carNameEmpty() {
        assertThatThrownBy(() -> CarValidator.validateName(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백");
        assertThatThrownBy(() -> CarValidator.validateName("  "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백");
    }

    @Test
    void carNameLong() {
        assertThatThrownBy(() -> CarValidator.validateName("abcdef"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자");
    }
}
