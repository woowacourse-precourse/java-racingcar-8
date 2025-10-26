package racingcar.view.input;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.view.exception.EmptyRoundInputException;
import racingcar.view.exception.InvalidRoundNumberInputException;

import java.lang.reflect.Method;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class RoundConsoleInputViewTest {

    private final RoundConsoleInputView inputView = new RoundConsoleInputView();

    @Test
    @DisplayName("입력값이 null 또는 공백이면 EmptyRoundInputException이 발생한다")
    void validateEmptyString_throwsException() throws Exception {
        Method validateEmptyString = RoundConsoleInputView.class.getDeclaredMethod("validateEmptyString", String.class);
        validateEmptyString.setAccessible(true);

        assertThatThrownBy(() -> validateEmptyString.invoke(inputView, new Object[]{null}))
                .getCause()
                .isInstanceOf(EmptyRoundInputException.class);

        assertThatThrownBy(() -> validateEmptyString.invoke(inputView, " "))
                .getCause()
                .isInstanceOf(EmptyRoundInputException.class);
    }

    @Test
    @DisplayName("숫자가 아닌 문자가 포함되면 InvalidRoundNumberInputException이 발생한다")
    void validateIsNumber_withNonNumericInput_throwsException() throws Exception {
        Method validateIsNumber = RoundConsoleInputView.class.getDeclaredMethod("validateIsNumber", String.class);
        validateIsNumber.setAccessible(true);

        assertThatThrownBy(() -> validateIsNumber.invoke(inputView, "12a"))
                .getCause()
                .isInstanceOf(InvalidRoundNumberInputException.class);

        assertThatThrownBy(() -> validateIsNumber.invoke(inputView, "abc"))
                .getCause()
                .isInstanceOf(InvalidRoundNumberInputException.class);
    }

    @Test
    @DisplayName("숫자만 포함된 문자열 입력 시 예외가 발생하지 않는다")
    void validateIsNumber_withNumericInput_success() throws Exception {
        Method validateIsNumber = RoundConsoleInputView.class.getDeclaredMethod("validateIsNumber", String.class);
        validateIsNumber.setAccessible(true);

        validateIsNumber.invoke(inputView, "123");
    }
}