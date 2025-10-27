package racingcar.validator;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class InputValidatorTest {

    @Test
    void tryCountNotInt() {
        assertThatThrownBy(() -> InputValidator.validateTryCount("five"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자");
    }

    @Test
    void tryCountZero() {
        assertThatThrownBy(() -> InputValidator.validateTryCount("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상");
    }

    @Test
    void tryCountValid() {
        InputValidator.validateTryCount("5");
    }
}
