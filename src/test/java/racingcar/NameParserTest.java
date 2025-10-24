package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.List;
import org.junit.jupiter.api.Test;

public class NameParserTest {
    @Test
    void 문자열_쉼표_기준_분리_테스트() {
        // given
        String input = "pobi,woni,jun";

        // when
        List<String> result = NameParser.parse(input);


        // then
        List<String> expected = List.of("pobi", "woni", "jun");
        assertThat(result).isEqualTo(expected);
    }
}
