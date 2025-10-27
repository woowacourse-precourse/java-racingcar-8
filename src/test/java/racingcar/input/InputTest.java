package racingcar.input;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.mockStatic;

import camp.nextstep.edu.missionutils.Console;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;
import racingcar.exception.ErrorMessage;

class InputTest {
    @Test
    @DisplayName("정상적인 숫자를 입력하면 정수로 반환된다")
    void readAttemptCount_WithValidNumber() {
        // given
        try (MockedStatic<Console> console = mockStatic(Console.class)) {
            console.when(Console::readLine).thenReturn("5");

            // when
            int result = Input.readAttemptCount();

            // then
            assertThat(result).isEqualTo(5);
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "가나다", "!@#", ""})
    @DisplayName("문자를 입력하면 예외가 발생한다")
    void readAttemptCount_WithNonNumericInput(String input) {
        // given
        try (MockedStatic<Console> console = mockStatic(Console.class)) {
            console.when(Console::readLine).thenReturn(input);

            // when & then
            assertThatThrownBy(() -> Input.readAttemptCount())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"1.5", "3.14", "0.5"})
    @DisplayName("실수를 입력하면 예외가 발생한다")
    void readAttemptCount_WithDecimalNumber(String input) {
        // given
        try (MockedStatic<Console> console = mockStatic(Console.class)) {
            console.when(Console::readLine).thenReturn(input);

            // when & then
            assertThatThrownBy(() -> Input.readAttemptCount())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
        }
    }

    @Test
    @DisplayName("공백을 입력하면 예외가 발생한다")
    void readAttemptCount_WithWhitespace() {
        // given
        try (MockedStatic<Console> console = mockStatic(Console.class)) {
            console.when(Console::readLine).thenReturn("   ");

            // when & then
            assertThatThrownBy(() -> Input.readAttemptCount())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"2147483648", "-2147483649"})
    @DisplayName("int 범위를 초과하는 숫자를 입력하면 예외가 발생한다")
    void readAttemptCount_WithNumberOutOfIntRange(String input) {
        // given
        try (MockedStatic<Console> console = mockStatic(Console.class)) {
            console.when(Console::readLine).thenReturn(input);

            // when & then
            assertThatThrownBy(() -> Input.readAttemptCount())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
        }
    }

}
