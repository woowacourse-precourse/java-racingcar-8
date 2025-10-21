package racingcar.common;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class InputSplitterTest {

    @Test
    void 콤마_기준으로_문자열_분리하기() {
        // given
        final String input = "pobi,woni,jun";

        // when
        final String[] split = InputSplitter.split(input);

        // then
        assertThat(split).hasSize(3);
        assertThat(split[0]).isEqualTo("pobi");
        assertThat(split[1]).isEqualTo("woni");
        assertThat(split[2]).isEqualTo("jun");
    }
}