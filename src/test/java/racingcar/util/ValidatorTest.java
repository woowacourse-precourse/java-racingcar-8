package racingcar.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class ValidatorTest {

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void validateCarName_emptyOrBlank_test(String emptyName) {
        List<String> names = Arrays.asList("pobi", emptyName, "jun");
        assertThatThrownBy(() -> Validator.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("car name can not be empty");
    }

    @ParameterizedTest
    @ValueSource(strings = {"sixname", "toolong"})
    void validateCarName_tooLong_test(String invalidName) {
        List<String> names = Arrays.asList("pobi", invalidName, "jun");
        assertThatThrownBy(() -> Validator.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("car name is too long");
    }

    @Test
    void validateCarNames_nullOrEmpty_test() {
        List<String> emptyList = Collections.emptyList();

        assertThatThrownBy(() -> Validator.validateCarNames(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("car names can not be empty.");

        assertThatThrownBy(() -> Validator.validateCarNames(emptyList))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("car names can not be empty.");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -10})
    void validateRoundCount_positive_test(int invalidCount) {
        assertThatThrownBy(() -> Validator.validateRoundCount(invalidCount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("round count can not be less than 1");
    }

    @Test
    void validate_test() {
        List<String> names = Arrays.asList("pobi", "woni", "jun");
        assertDoesNotThrow(() -> Validator.validateCarNames(names));
        assertDoesNotThrow(() -> Validator.validateRoundCount(5));
    }
}