package racingcar.common.parser;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.parser.InputParser;

class InputParserTest {

    @Test
    @DisplayName("입력된 문자열을 쉼표로 구분하고, 각 이름의 공백을 제거하여 리스트로 반환한다.")
    void 입력_문자열_쉼표_구분_및_공백_제거() {
        // given
        String input = "pobi,woni ,jun";

        // when
        List<String> result = InputParser.split(input);

        // then
        assertEquals(List.of("pobi", "woni", "jun"), result);
    }
}
