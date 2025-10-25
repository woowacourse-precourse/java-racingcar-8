package racingcar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class InputParserTest {

    @Test
    void 자동차_이름_파싱_정상입니다() {
        List<String> names = InputParser.parseCarNames("pobi, woni, jun");
        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 이름_길이_경계값_허용합니다() {
        List<String> names = InputParser.parseCarNames("abcde");
        assertThat(names).containsExactly("abcde");
    }

    @Test
    void 빈_토큰_검출합니다() {
        assertThatThrownBy(() -> InputParser.parseCarNames("pobi,,jun"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어");
        assertThatThrownBy(() -> InputParser.parseCarNames("pobi,"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어");
    }

    @Test
    void 이름_길이_초과시_예외입니다() {
        assertThatThrownBy(() -> InputParser.parseCarNames("abcdef"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자");
    }

    @Test
    void 시도횟수_정상입니다() {
        assertThat(InputParser.parseRounds("1")).isEqualTo(1);
        assertThat(InputParser.parseRounds("  3 ")).isEqualTo(3);
    }

    @Test
    void 시도횟수_음수나_0_또는_문자면_예외입니다() {
        assertThatThrownBy(() -> InputParser.parseRounds("0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> InputParser.parseRounds("-2"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> InputParser.parseRounds("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}

