package racingcar.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.util.ErrorMessage.*;

class ValidatorTest {

    @Test
    void 정상_이동_횟수_테스트() {
        String tryCountInput = "5";

        int tryCount = Validator.validateTryCount(tryCountInput);

        assertThat(tryCount).isEqualTo(5);
    }

    @Test
    void 예외_이동_횟수_테스트() {
        String tryCountInput = "0";

        assertThatThrownBy(() -> Validator.validateTryCount(tryCountInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(COUNT_NOT_POSITIVE.getMessage());
    }

    @Test
    void 이동_횟수_빈값_테스트() {
        String tryCountInput = "   ";

        assertThatThrownBy(() -> Validator.validateTryCount(tryCountInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(COUNT_IS_BLANK.getMessage());
    }

    @Test
    void 이동_횟수가_숫자가_아닌_경우() {
        String tryCountInput = "abc";

        assertThatThrownBy(() -> Validator.validateTryCount(tryCountInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(COUNT_NOT_A_NUMBER.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1", "-10", "-999"})
    void 이동_횟수가_음수인_경우(String input) {
        assertThatThrownBy(() -> Validator.validateTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(COUNT_NOT_POSITIVE.getMessage());
    }

    @Test
    void 정상_이름의_자동차인_경우() {
        String carName = "pobi";

        Validator.validateCarName(carName);
    }

    @Test
    void 자동차_이름은_5자_이하여야_한다() {
        String carName = "12345";

        Validator.validateCarName(carName);
    }

    @Test
    void 자동차_이름이_5자를_초과하면_예외() {
        String carName = "123456";

        assertThatThrownBy(() -> Validator.validateCarName(carName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NAME_TOO_LONG.getMessage());
    }

    @Test
    void 이름이_빈값인_자동차인_경우() {
        String carName = "   ";

        assertThatThrownBy(() -> Validator.validateCarName(carName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NAME_IS_BLANK.getMessage());
    }

    @Test
    void 자동차_이름이_null인_경우() {
        String carName = null;

        assertThatThrownBy(() -> Validator.validateCarName(carName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NAME_IS_BLANK.getMessage());
    }
}
