package racingcar.util;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ParserTest {

    @Test
    @DisplayName("콤마로 나누는 테스트")
    void splitByComma() {
        // given
        String input = "pobi,RPG,jun";

        // when
        List<String> result = Parser.splitByComma(input);

        // then
        List<String> expected = List.of("pobi", "RPG", "jun");
        assertEquals(expected, result);
        assertEquals(3, result.size());
    }

    @Test
    @DisplayName("콤마로 나누는 테스트: 콤마가 없는 경우")
    void splitByComma_noComma() {
        // given
        String input = "pobi";

        // when
        List<String> result = Parser.splitByComma(input);

        // then
        List<String> expected = List.of("pobi");
        assertEquals(expected, result);
        assertEquals(1, result.size());
    }

    @Test
    @DisplayName("String을 int로 바뀌는지 확인하는 테스트")
    void parseToInteger() {
        // given
        String input = "123";

        // when
        int result = Parser.parseToInteger(input);

        // then
        assertEquals(123, result);
    }

    @Test
    @DisplayName("String에서 음수가 들어와서 예외 발생하는지 확인하는 테스트")
    void parseToIntegerStringFailTest(){
        // given
        String input = "pobi";

        // then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> Parser.parseToInteger(input));

        // "음수는 불가능 합니다." 메시지 확인
        assertEquals("숫자만 들어올 수 있습니다.", exception.getMessage());
    }

    @Test
    @DisplayName("String에서 음수가 들어와서 예외 발생하는지 확인하는 테스트")
    void parseToIntegerFailTest(){
        // given
        String input = "-5";

        // then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> Parser.parseToInteger(input));

        // "음수는 불가능 합니다." 메시지 확인
        assertEquals("음수는 불가능 합니다.", exception.getMessage());
    }
}