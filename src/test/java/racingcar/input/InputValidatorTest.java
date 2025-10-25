package racingcar.input;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.constant.ErrorMessage;

public class InputValidatorTest {

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void 입력이_null_빈_문자열_또는_공백으로만_이루어진_경우_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> InputValidator.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_INPUT.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"pobi,woni,jun", "5"})
    void 입력이_유효한_문자열인_경우_예외가_발생하지_않는다(String input) {
        // act & assert
        assertThatCode(() -> InputValidator.validate(input))
                .doesNotThrowAnyException();
    }
}
