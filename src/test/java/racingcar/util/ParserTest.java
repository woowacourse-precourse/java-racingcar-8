package racingcar.util;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ParserTest {
    @Test
    void 문자열을_쉼표로_구분하여_파싱() {
        String input = "pobi, woni, tjdakf";

        var result = Parser.parseCarNames(input);

        assertThat(result).containsExactly("pobi", "woni", "tjdakf");
    }

    @Test
    void 이름_앞뒤_공백_제거() {
        String input = "pobi , woni, tjdakf ";

        var result = Parser.parseCarNames(input);

        assertThat(result).containsExactly("pobi", "woni", "tjdakf");
    }

    @Test
    void 빈_입력은_빈_문자열_반환() {
        String input = "";

        var result = Parser.parseCarNames(input);

        assertThat(result).containsExactly("");
    }

    @Test
    void 연속된_구분자는_빈_문자열_반환() {
        String input = "pobi,, tjdakf";

        var result = Parser.parseCarNames(input);

        assertThat(result).containsExactly("pobi", "", "tjdakf");
    }

    @Test
    void 구분자로_끝나면_마지막_빈_문자열_반환() {
        String input = "pobi, woni, tjdakf,";

        var result = Parser.parseCarNames(input);

        assertThat(result).containsExactly("pobi", "woni", "tjdakf", "");
    }
}