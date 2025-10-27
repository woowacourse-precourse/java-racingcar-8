package racingcar.util;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;
import static racingcar.constant.Constant.EXCEPTION_BLACK_INPUT;
import static racingcar.constant.Constant.EXCEPTION_CHAR_INPUT;

class RoundNumberValidatorTest {
    @ParameterizedTest
    @CsvSource({"'-1234'", "'가나다'", "//////"})
    void 횟수에_문자가_있을때_예외_처리(String testInput) {
        Assertions.assertThatThrownBy(() -> RoundNumberValidator.validate(testInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(EXCEPTION_CHAR_INPUT);
    }

    @ParameterizedTest
    @CsvSource({"''", "' '", "'  '"})
    void 횟수에_공백이_있을때_예외_처리(String testInput) {
        Assertions.assertThatThrownBy(() -> RoundNumberValidator.validate(testInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(EXCEPTION_BLACK_INPUT);
    }
}