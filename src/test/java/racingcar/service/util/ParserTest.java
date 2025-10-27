package racingcar.service.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ParserTest {
    @Test
    @DisplayName("문자열을 , 기준으로 자동차 이름을 분리하여 리스트로 반환한다")
    void parse() {
        // given
        String input = "pobi,woni,jun";

        // when
        List<String> cars =  Parser.splitByComma(input);

        // then
        assertEquals(List.of("pobi", "woni", "jun"), cars);
    }
}