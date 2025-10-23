package racingcar.support;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class NameParserTest {

    private final NameParser parser = new NameParser();

    @Test
    void 쉼표_기준_구분_테스트() {
        String input = "pobi, woni ,  jun";

        List<String> names = parser.parse(input);

        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @Test
    void null_입력값_테스트() {
        assertThatThrownBy(() -> parser.parse(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차의 이름을 입력");
    }

    @Test
    void 빈_입력값_테스트() {
        String input = "pobi,,jun";

        assertThatThrownBy(() -> parser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("빈 이름");
    }

    @Test
    void 이름_6자_이상_테스트() {
        String input = "abcdef,pobi";

        assertThatThrownBy(() -> parser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하");
    }

    @Test
    void 이름_중복_테스트() {
        String input = "pobi,pobi";

        assertThatThrownBy(() -> parser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    @Test
    void 자동차_2대_미만_테스트() {
        String input = "pobi";

        assertThatThrownBy(() -> parser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("최소 2대");
    }

    @Test
    void 이름_정상_입력_테스트() {
        String input = "pobi,woni,jun";

        List<String> names = parser.parse(input);

        assertThat(names).hasSize(3);
        assertThat(names).containsExactly("pobi", "woni", "jun");
    }
}
