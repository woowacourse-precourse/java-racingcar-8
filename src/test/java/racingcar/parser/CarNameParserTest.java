package racingcar.parser;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CarNameParserTest {
    @Test
    void 지정된_delimiter를_기준으로_파싱을_수행한다() {
        String input = "pobi,woni,철수,영희";
        List<String> parsedNames = CarNameParser.parse(input);
        Assertions.assertThat(parsedNames)
                .hasSize(4)
                .containsExactly("pobi", "woni", "철수", "영희");
    }
}
