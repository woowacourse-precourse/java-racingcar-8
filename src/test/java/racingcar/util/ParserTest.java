package racingcar.util;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Parser")
class ParserTest {

    @Test
    @DisplayName("자동차 이름 문자열을 쉼표(,) 기준으로 분리한다")
    void splitCarNamesByComma() {
        // given
        Parser parser = new Parser();
        String input = "pobi,woni,jun";

        // when
        List<String> names = parser.parseCarNames(input);

        // then
        assertThat(names).containsExactly("pobi", "woni", "jun");
    }
}