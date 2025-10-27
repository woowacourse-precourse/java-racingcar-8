package racingcar.model;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.util.ExceptionMessages;

public class RaceNumberTest {

    @DisplayName("[예외] 범위 밖 입력 예외 처리 - 1 미만")
    @Test
    void handleUnderMinimum() {
        assertThatThrownBy(() -> new RaceNumber("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ExceptionMessages.RACE_NUMBER_UNDER_MINIMUM.get());

    }

    @DisplayName("[예외] 범위 밖 입력 예외 처리 - int 범위")
    @Test
    void handleLongName() {
        assertThatThrownBy(() -> new RaceNumber("2147483648"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ExceptionMessages.RACE_NUMBER_WRONG_FORMAT.get());

    }

    @DisplayName("[예외] 범위 밖 입력 예외 처리 - 문자")
    @Test
    void handleSpecialCharacters() {
        assertThatThrownBy(() -> new RaceNumber("-#/$^\\"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ExceptionMessages.RACE_NUMBER_WRONG_FORMAT.get());

    }

    @DisplayName("[예외] 빈 입력 예외 처리")
    @Test
    void handleEmptyString() {
        assertThatThrownBy(() -> new RaceNumber(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ExceptionMessages.INPUT_EMPTY.get());

    }

    @DisplayName("[예외] null 입력 예외 처리")
    @Test
    void handleNullInput() {
        assertThatThrownBy(() -> new RaceNumber(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ExceptionMessages.INPUT_NULL.get());

    }
}
