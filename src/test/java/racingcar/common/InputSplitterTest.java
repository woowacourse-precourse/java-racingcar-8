package racingcar.common;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class InputSplitterTest {

    @ValueSource(strings = {"pobi,woni,jun", "pobi, woni, jun", " pobi , woni , jun "})
    @ParameterizedTest(name = "입력: {0}")
    void 콤마_기준으로_문자열_분리하기(final String input) {
        // when
        final List<String> names = InputSplitter.split(input);

        // then
        assertThat(names).hasSize(3);
        assertThat(names.get(0)).isEqualTo("pobi");
        assertThat(names.get(1)).isEqualTo("woni");
        assertThat(names.get(2)).isEqualTo("jun");
    }
}