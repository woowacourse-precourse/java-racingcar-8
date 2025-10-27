package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

public class InputParserTest {

    @Test
    @DisplayName("쉼표로 구분된 자동차 이름을 파싱할 수 있다")
    void parseCarNames() {
        List<String> names = InputParser.parseCarNames("pobi,woni,java");

        Assertions.assertThat(names).containsExactly("pobi", "woni", "java");
    }
}
