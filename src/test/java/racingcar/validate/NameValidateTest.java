package racingcar.validate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class NameValidateTest {
    @Test
    void 길이_5이하(){
        NameValidate validate = new NameValidate();
        String name = "abcde";
        assertEquals(name, validate.name(name));
    }

    @Test
    void 길이_5초과(){
        NameValidate validate = new NameValidate();
        String name = "abcdef";
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> validate.name(name));
        assertEquals("자동차의 이름은 5자 이하만 가능합니다.", e.getMessage());
    }
}
