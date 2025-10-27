package racingcar;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class InputViewTest {

    InputView inputView = new InputView();

    @Test
    void validateCarNames_throwException_whenInputIsBlankOrNull() {
        final String emptyInput = " ";
        final String nullInput = null;

        assertThrows(IllegalArgumentException.class, () -> inputView.validateCarNames(emptyInput));
        assertThrows(IllegalArgumentException.class, () -> inputView.validateCarNames(nullInput));
    }

    @Test
    void validateCarNames_throwException_whenNameIsNotUnique() {
        final String names = "abc,abc";

        assertThrows(IllegalArgumentException.class, () -> inputView.validateCarNames(names));
    }

    @Test
    void validateCarNames_throwException_whenNameIsLongerThanFive() {
        final String names = "abcefe";

        assertThrows(IllegalArgumentException.class, () -> inputView.validateCarNames(names));
    }

    @Test
    void validateTryCount_throwException_whenCountIsNegative() {
        final String tryCount = "-5";

        assertThrows(IllegalArgumentException.class, () -> inputView.validateTryCount(tryCount));
    }

    @Test
    void validateTryCount_throwException_whenCountIsNotInteger() {
        final String tryCount = "1.3";

        assertThrows(IllegalArgumentException.class, () -> inputView.validateTryCount(tryCount));
    }
}