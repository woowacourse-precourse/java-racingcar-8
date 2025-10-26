package domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class InputValidatorTest {
    private static final String NAME_LENGTH_ERROR_MESSAGE = "Car name must not exceed 5 characters";
    private static final String NAME_FORMAT_ERROR_MESSAGE = "Car name must contain only letters and numbers";
    private static final String COUNT_ERROR_MESSAGE = "Try count must positive";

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
}