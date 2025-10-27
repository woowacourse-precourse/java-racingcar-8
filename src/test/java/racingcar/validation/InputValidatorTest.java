package racingcar.validation;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.message.ExceptionMessage;

public class InputValidatorTest {

    @ParameterizedTest
    @ValueSource(strings = {" ", "\t", "\n"})
    @DisplayName("입력값이 null 또는 공백이면 예외 발생(EMPTY_INPUT)")
    void empty(String input) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> InputValidator.notEmpty(input, ExceptionMessage.EMPTY_INPUT.getMessage()))
                .withMessageContaining(ExceptionMessage.EMPTY_INPUT.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"pobi,woni,jun", "pobi"})
    @DisplayName("입력값이 비어있지 않으면 통과")
    void ok(String input) {
        assertThatCode(() -> InputValidator.notEmpty(input, ExceptionMessage.EMPTY_INPUT.getMessage()))
                .doesNotThrowAnyException();
    }
}
