package racingcar.util;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class InputParserTest {

    @Test
    void 콤마로_구분된_이름을_분리해서_리스트로_반환한다() {
        String input = "pobi, woni, jun";

        assertThat(InputParser.parseSplitNames(input)).containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 이동횟수_입력_문자열을_정수로_변환한다() {
        String input = "5";

        assertThat(InputParser.parseToPositiveInt(input)).isEqualTo(5);
    }

    @Test
    void 이동횟수_문자열에_포함된_정수가_음수인_경우_예외처리() {
        String input = "-1";

        assertThatThrownBy(() -> InputParser.parseToPositiveInt(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이동횟수_입력이_정수가_아닌_경우_예외처리() {
        String input = "abd";

        assertThatThrownBy(() -> InputParser.parseToPositiveInt(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
