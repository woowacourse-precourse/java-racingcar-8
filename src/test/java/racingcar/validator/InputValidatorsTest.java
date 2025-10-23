package racingcar.validator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

class InputValidatorsTest {
    InputValidators validators = new InputValidators();

    @Test
    void isEmpty() {
        assertThat(validators.isNonEmpty("후후")).isTrue();
        assertThatThrownBy(() -> validators.isNonEmpty("")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void isNumeric() {
        assertThat(validators.isNumeric("012")).isTrue();
        assertThat(validators.isNumeric("0")).isTrue();
        assertThat(validators.isNumeric("12")).isTrue();
        assertThatThrownBy(() -> validators.isNumeric("숫자12")).isInstanceOf(IllegalArgumentException.class);
    }
}