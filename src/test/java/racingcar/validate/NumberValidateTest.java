package racingcar.validate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class NumberValidateTest {
    @Test
    void 시도횟수_숫자변환_성공() {
        int count = NumberValidate.count("5");
        assertEquals(5, count);
    }

    @Test
    void 시도횟수_숫자변환_실패_숫자아님() {
        assertThrows(IllegalArgumentException.class, () -> NumberValidate.count("five"));
    }

    @Test
    void 시도횟수_숫자변환_실패_소숫점() {
        assertThrows(IllegalArgumentException.class, () -> NumberValidate.count("5.1"));
    }
}
