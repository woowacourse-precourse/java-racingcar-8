package racingcar.util;

import org.junit.jupiter.api.Test;
import racingcar.error.ErrorMessages;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarNameValidatorTest {
    @Test
    void 자동차_이름_빈_문자열_예외_테스트() {
        //given
        String name = "";

        //when & then
        assertThatThrownBy(() -> CarNameValidator.validate(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.BLANK_CAR_NAME);
    }

    @Test
    void 자동차_이름_5글자_초과_예외_테스트() {
        //given
        String name = "carName";

        //when & then
        assertThatThrownBy(() -> CarNameValidator.validate(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.CAR_NAME_LENGTH_EXCEEDED);
    }

    @Test
    void 자동차_이름_5글자_이하_정상_테스트() {
        //given
        String name = "car";

        //when & then
        assertThatCode(() -> CarNameValidator.validate(name))
                .doesNotThrowAnyException();
    }
}
