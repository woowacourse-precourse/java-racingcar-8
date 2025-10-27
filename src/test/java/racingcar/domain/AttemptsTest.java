package racingcar.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.exception.ErrorMessage;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class AttemptsTest {

    @ParameterizedTest
    @ValueSource(strings = {"0", "5"})
    void 시도횟수가_정상적으로_생성된다(String rawInput) {
        Attempts attempts = new Attempts(rawInput);
        assertEquals(Integer.parseInt(rawInput), attempts.getCount());
    }

    @Test
    void 시도횟수가_음수면_예외가_발생한다() {
        String rawInput = "-3";
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Attempts(rawInput);
        });
        assertEquals(ErrorMessage.ATTEMPTS_LESS_THAN_ZERO, exception.getMessage());
    }

    @ParameterizedTest
    @NullAndEmptySource
    void 시도횟수가_널이거나_비어있으면_예외가_발생한다(String rawInput) {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Attempts(rawInput);
        });
        assertEquals(ErrorMessage.ATTEMPTS_NOT_NUMBER, exception.getMessage());

    }

    @ParameterizedTest
    @ValueSource(strings = {"a", "1b", "1.5"})
    void 시도횟수가_숫자가_아니면_예외가_발생한다(String rawInput) {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Attempts(rawInput);
        });
        assertEquals(ErrorMessage.ATTEMPTS_NOT_NUMBER, exception.getMessage());
    }

}