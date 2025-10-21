package racingcar.io.input;

import static org.junit.jupiter.api.Assertions.*;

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
}