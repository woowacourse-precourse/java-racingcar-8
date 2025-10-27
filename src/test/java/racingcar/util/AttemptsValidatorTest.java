package racingcar.util;

import org.junit.jupiter.api.Test;
import racingcar.error.ErrorMessages;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class AttemptsValidatorTest {
    @Test
    void 음수값_예외_테스트() {
        //given
        int attempts = -1;

        //when & then
        assertThatThrownBy(() -> AttemptsValidator.validate(attempts))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.ATTEMPTS_UNDER_MINIMUM);
    }

    @Test
    void 정수_정상_테스트() {
        //given
        int attempts = 5;

        //when & then
        assertThatCode(() -> AttemptsValidator.validate(attempts))
                .doesNotThrowAnyException();
    }
}
