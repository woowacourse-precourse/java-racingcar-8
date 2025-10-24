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
    @DisplayName("잘못된 입력: 마지막 쉼표로 인해 빈 이름이 포함되면 예외 발생")
    void 잘못된_입력_마지막_쉼표() {
        assertThrows(IllegalArgumentException.class, () -> NameParser.parse("pobi,재우,"));
    }

    @Test
    @DisplayName("잘못된 입력: 중간에 공백 이름이 포함되면 예외 발생")
    void 잘못된_입력_공백_포함() {
        assertThrows(IllegalArgumentException.class, () -> NameParser.parse("pobi, ,재우"));
    }

    @Test
    @DisplayName("잘못된 입력: 중복된 이름이 포함되면 예외 발생")
    void 중복_이름_예외() {
        assertThrows(IllegalArgumentException.class, () -> NameParser.parse("pobi,pobi,재우"));
    }
}
