package racingcar.io.input;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputParserTest {

    @Test
    @DisplayName("쉼표로 구분된 자동차 이름 문자열을 올바르게 파싱한다.")
    void should_parse_car_names_correctly() {
        String input = "car1,car2,car3";
        List<String> expected = List.of(new String[]{"car1", "car2", "car3"});
        List<String> result = InputParser.parseNames(input);
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("빈 문자열을 입력할 경우 예외가 발생한다.")
    void should_throw_exception_for_empty_input() {
        String input = "   ";
        assertThrows(IllegalArgumentException.class, () -> {
            InputParser.parseNames(input);
        });
    }

    @Test
    @DisplayName("null 입력 시 예외가 발생한다.")
    void should_throw_exception_for_null_input() {
        String input = null;
        assertThrows(IllegalArgumentException.class, () -> {
            InputParser.parseNames(input);
        });
    }
}
