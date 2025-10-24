package racingcar.validate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.parser.NameParser;

public class NameValidateTest {
    @Test
    void 길이_5이하(){
        String name = "abcde";
        assertEquals(name, NameValidate.name(name));
    }

    @Test
    void 길이_5초과(){
        String name = "abcdef";
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> NameValidate.name(name));
        assertEquals("자동차의 이름은 5자 이하만 가능합니다.", e.getMessage());
    }
}
