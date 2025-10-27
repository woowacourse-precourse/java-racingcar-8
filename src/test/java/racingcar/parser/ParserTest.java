package racingcar.parser;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class ParserTest {
    @Test
    void 쉼표로_구분된_이름_파싱() {
        String[] result = Parser.parseCarNames("pobi,woni,jun");

        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 공백_포함_이름_파싱시_trim_처리() {
        String[] result = Parser.parseCarNames(" pobi , woni , jun ");

        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 단일_이름_파싱() {
        String[] result = Parser.parseCarNames("pobi");

        assertThat(result).containsExactly("pobi");
    }
}