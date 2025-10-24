package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

public class NameParserTest {
    private void assertIllegalArgument(String input, String expectedMessage) {
        assertThatThrownBy(() -> NameParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(expectedMessage);
    }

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

    @Test
    void 입력이_빈_경우_테스트() {
        assertIllegalArgument(" ", "빈 문자열입니다.");
    }

    @Test
    void 쉼표만_입력된_경우_테스트() {
        assertIllegalArgument(",", "쉼표(,)만 입력되었습니다.");
    }

    @Test
    void 쉼표_사이_공백만_있는_경우_테스트() {
        assertIllegalArgument("pobi,  ,jun", "비어있는 이름이 있습니다.");
    }
}
