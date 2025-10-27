package racingcar.util;

import org.junit.jupiter.api.Test;
import racingcar.error.ErrorMessages;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class NumberOfCarValidatorTest {
    @Test
    void 자동차_대수_1대_예외_테스트() {
        //given
        int carCount = 1;

        //when & then
        assertThatThrownBy(() -> NumberOfCarValidator.validate(carCount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.CAR_COUNT_UNDER_MINIMUM);
    }

    @Test
    void 자동차_대수_3대_정상_테스트() {
        //given
        int carCount = 3;

        //when & then
        assertThatCode(() -> NumberOfCarValidator.validate(carCount))
                .doesNotThrowAnyException();
    }
}
