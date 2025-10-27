package racingcar.parser;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class InputParserTest {
    private InputParser parser;

    @BeforeEach
    void setUp() {
        parser = new InputParser();
    }

    @Test
    void 쉼표로_구분된_이름_파싱() {
        String[] result = parser.parseCarNames("pobi,woni,jun");

        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 공백_포함_이름_파싱시_trim_처리() {
        String[] result = parser.parseCarNames(" pobi , woni , jun ");

        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 단일_이름_파싱() {
        String[] result = parser.parseCarNames("pobi");

        assertThat(result).containsExactly("pobi");
    }

    @Test
    void 빈_문자열_포함_파싱() {
        String[] result = parser.parseCarNames("pobi,,jun");

        assertThat(result).containsExactly("pobi", "", "jun");
    }
}