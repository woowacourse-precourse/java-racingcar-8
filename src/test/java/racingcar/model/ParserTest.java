package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ParserTest {

    @Test
    void 파싱_작동_확인() {
        assertThat(Parser.parse("pobi,woni,jun"))
                .hasSize(3)
                .contains("pobi", "woni", "jun");
    }
}