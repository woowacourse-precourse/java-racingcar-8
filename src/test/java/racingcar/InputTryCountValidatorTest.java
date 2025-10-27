package racingcar;

import org.junit.jupiter.api.Test;
import racingcar.util.InputTryCountValidator;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class InputTryCountValidatorTest {
    @Test
    void 숫자가_아닌_입력값() {
        assertThatThrownBy(() -> InputTryCountValidator.validateTryCount("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("정수만");
    }

    @Test
    void 실수형_입력값() {
        assertThatThrownBy(() -> InputTryCountValidator.validateTryCount("1.5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("정수만");
    }

    @Test
    void 음수_입력값() {
        assertThatThrownBy(() -> InputTryCountValidator.validateTryCount("-3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1이상");
    }

    @Test
    void 정수범위를_초과한_입력값() {
        assertThatThrownBy(() -> InputTryCountValidator.validateTryCount("99999999999999"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("큽니다");
    }

    @Test
    void 정상적인_정수_입력값() {
        int result = InputTryCountValidator.validateTryCount("5");
        assertThat(result).isEqualTo(5);
    }
}
