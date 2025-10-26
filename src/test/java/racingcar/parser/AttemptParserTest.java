package racingcar.parser;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AttemptParserTest {

    @Test
    @DisplayName("유효한 양수 입력 시 Integer로 파싱 성공")
    void parseAttemptSuccess() {
        String validCount = "5";

        Integer result = AttemptParser.parseAttempt(validCount);

        assertNotNull(result);
        assertEquals(5, result);
    }

    @Test
    @DisplayName("숫자가 아닌 문자열 입력 시 IllegalArgumentException 발생")
    void throwExceptionWhenInputIsNotNumeric() {
        String invalidInput = "abc";

        assertThrows(IllegalArgumentException.class, () -> AttemptParser.parseAttempt(invalidInput));
    }

    @Test
    @DisplayName("0 입력 시 IllegalArgumentException 발생")
    void throwExceptionWhenInputIsZero() {
        String zeroInput = "0";

        assertThrows(IllegalArgumentException.class, () -> AttemptParser.parseAttempt(zeroInput));
    }

    @Test
    @DisplayName("음수 입력 시 IllegalArgumentException 발생")
    void throwExceptionWhenInputIsNegative() {
        String negativeInput = "-1";

        assertThrows(IllegalArgumentException.class, () -> AttemptParser.parseAttempt(negativeInput));
    }

}