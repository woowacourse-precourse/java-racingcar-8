package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_EMPTY;
import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_TOO_LONG;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class CarTest {

    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    void 이름이_빈_문자열_또는_공백으로만_이루어진_경우_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> Car.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_CAR_NAME_EMPTY.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {" strawberry", "pineapple"})
    void 이름이_5자를_초과한_경우_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> Car.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_CAR_NAME_TOO_LONG.getMessage());
    }
    
    @ParameterizedTest
    @ValueSource(strings = {"extra    ", "pobi", " woni ", "jun"})
    void 이름이_유효하면_예외가_발생하지_않는다(String input) {
        // act & assert
        assertThatCode(() -> Car.of(input))
                .doesNotThrowAnyException();
    }
}
