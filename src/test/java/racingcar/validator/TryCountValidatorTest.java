package racingcar.validator;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

public class TryCountValidatorTest {

    @Test
    void 정수_아님이면_예외() {
        assertThatThrownBy(() -> TryCountValidator.parseAndValidate("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 숫자_0_이하이면_예외() {
        assertThatThrownBy(() -> TryCountValidator.parseAndValidate("0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TryCountValidator.parseAndValidate("-3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 양의_정수면_통과() {
        int v = TryCountValidator.parseAndValidate("5");
        assertThat(v).isEqualTo(5);
    }
}
