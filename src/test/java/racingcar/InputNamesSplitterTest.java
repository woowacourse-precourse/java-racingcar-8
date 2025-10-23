package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class InputNamesSplitterTest {

    InputNamesSplitter inputNamesSplitter;

    @BeforeEach
    void setUp() {
        inputNamesSplitter = new InputNamesSplitter();
    }

    @Test
    void 콤마로_구분된_이름을_분리해서_리스트로_반환한다() {
        String input = "pobi, woni, jun";

        Assertions.assertThat(inputNamesSplitter.getSplitNames(input)).containsExactly("pobi", "woni", "jun");
    }
}
