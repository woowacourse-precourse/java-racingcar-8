package racingcar.parser;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class NameParserTest {
    @Test
    void 올바른_입력(){
        List<String> result = NameParser.parse("pobi,재우,car12");
        assertEquals(List.of("pobi", "재우", "car12"), result);
    }

    @Test
    void 잘못된_입력_잘못된_구분자(){
        assertThrows(IllegalArgumentException.class, () -> NameParser.parse("pobi,재우,car.123"));
    }

    @Test
    void 잘못된_입력_마지막_쉼표() {
        assertThrows(IllegalArgumentException.class, () -> NameParser.parse("pobi,재우,"));
    }

    @Test
    void 잘못된_입력_공백_포함() {
        assertThrows(IllegalArgumentException.class, () -> NameParser.parse("pobi, ,재우"));
    }

    @Test
    void 중복_이름_예외() {
        assertThrows(IllegalArgumentException.class, () -> NameParser.parse("pobi,pobi,재우"));
    }

    @Test
    void 공백이_포함된_이름_트림() {
        List<String> result = NameParser.parse("  pobi, 재우,car 1");
        assertEquals("pobi", result.get(0));
        assertEquals("재우", result.get(1));
        assertEquals("car 1", result.get(2));
    }

}
