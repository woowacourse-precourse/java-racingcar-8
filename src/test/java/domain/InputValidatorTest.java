package domain;

import static constants.ErrorMessages.COUNT_ERROR_MESSAGE;
import static constants.ErrorMessages.NAME_FORMAT_ERROR_MESSAGE;
import static constants.ErrorMessages.NAME_LENGTH_ERROR_MESSAGE;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class InputValidatorTest {

    private static final InputValidator validator = new InputValidator();

    @Test
    void validateCarName_CarNameIsLongerThan5Characters_ThrowsException() {
        //given
        List<String> carNames = List.of("more than 5 characters");

        //then
        assertThatThrownBy(() -> validator.validateCarName(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NAME_LENGTH_ERROR_MESSAGE);
    }

    @Test
    void validateCarName_CarNameIsUnvalid_ThrowsException() {
        //given
        List<String> carNames = List.of("-&&#");

        //then
        assertThatThrownBy(() -> validator.validateCarName(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NAME_FORMAT_ERROR_MESSAGE);
    }

    @Test
    void validateTryCount_TryCountIsZero_ThrowsException() {
        //given
        int tryCount = 0;

        //then
        assertThatThrownBy(() -> validator.validateTryCount(tryCount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(COUNT_ERROR_MESSAGE);
    }
}