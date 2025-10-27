package racingcar.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.exception.ErrorMessage;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class CarNameTest {

    @ParameterizedTest
    @ValueSource(strings = {"a", "abcde", "car12  ", "  car21"})
    void 이름이_정상적으로_생성된다(String rawName) {
        CarName carName = new CarName(rawName);
        assertEquals(rawName.trim(), carName.getName());
    }

    @Test
    void 이름이_널이면_예외가_발생한다() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new CarName(null);
        });
        assertEquals(ErrorMessage.CAR_NAME_NOT_NULL, exception.getMessage());
    }

    @Test
    void 이름이_빈_문자열이면_예외가_발생한다() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new CarName("   ");
        });
        assertEquals(ErrorMessage.CAR_NANE_LENGTH_INVALID, exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"abcdef", "abc de"})
    void 이름이_최대_길이를_초과하면_예외가_발생한다(String rawName) {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new CarName(rawName);
        });
        assertEquals(ErrorMessage.CAR_NANE_LENGTH_INVALID, exception.getMessage());
    }

}