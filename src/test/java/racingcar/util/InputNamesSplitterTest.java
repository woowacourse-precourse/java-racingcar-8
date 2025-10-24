package racingcar.util;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

public class InputNamesSplitterTest {

    @Test
    void 콤마로_구분된_이름을_분리해서_리스트로_반환한다() {
        String input = "pobi, woni, jun";

        Assertions.assertThat(InputNamesSplitter.getSplitNames(input)).containsExactly("pobi", "woni", "jun");
    }
}
