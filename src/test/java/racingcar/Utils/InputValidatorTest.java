package racingcar.Utils;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class InputValidatorTest {
    InputValidator inputValidator;

    @BeforeEach
    void setUp() {
        inputValidator = new InputValidator();
    }

    @ParameterizedTest
    @ValueSource (strings = {"Car1,Car2,Car3","!,@#$%^,&*()" ,"ABCDE,FGHIJ,KLMNO,PQRST,UVWXY,z1234,56789,00000"})
    void InputValidator_ValidateCarNames_ValidTest(String input) {
        List<String> expectedNames = List.of(input.split(","));

        assertDoesNotThrow(() -> {
            inputValidator.validateCarNames(expectedNames);
        });
    }

    @ParameterizedTest
    @ValueSource (strings = {"Car1,,Car3","Car1, ,Car3" ,"Car1,Car2,Car003"})
    void InputValidator_ValidateCarNames_InvalidTest(String input) {
        List<String> invalidNames = List.of(input.split(","));

        assertThrows(IllegalArgumentException.class, () -> {
            inputValidator.validateCarNames(invalidNames);
        });
    }

    @ParameterizedTest
    @ValueSource (strings = {"1", "5", "10000"})
    void InputValidator_ValidateAttemptCount_ValidTest(String input) {
        assertDoesNotThrow(() -> {
            inputValidator.validateStepCount(input);
        });
    }

    @ParameterizedTest
    @ValueSource (strings = {"0", "-1", "abc", "1.5", ""})
    void InputValidator_ValidateAttemptCount_InvalidTest(String input) {
        assertThrows(IllegalArgumentException.class, () -> {
            inputValidator.validateStepCount(input);
        });
    }
}
