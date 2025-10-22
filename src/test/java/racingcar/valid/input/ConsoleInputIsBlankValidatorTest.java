package racingcar.valid.input;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleInputIsBlankValidatorTest {

    private final ConsoleInputIsBlankValidator consoleInputIsBlankValidator = new ConsoleInputIsBlankValidator();

    @DisplayName("사용자 입력이 완전히 비어있다.")
    @Test
    void input_data_blank_ThrownException() {
        // given
        String input = "";

        // when - then
        Assertions.assertThatThrownBy(() -> consoleInputIsBlankValidator.valid(input))
                .isInstanceOf(IllegalArgumentException.class);

    }

    @DisplayName("사용자 입력이 공백으로만 아루어져 있다.")
    @Test
    void input_data_only_blank_ThrownException() {
        // given
        String input = "             ";

        // when - then
        Assertions.assertThatThrownBy(() -> consoleInputIsBlankValidator.valid(input))
                .isInstanceOf(IllegalArgumentException.class);

    }


}