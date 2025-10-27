package racingcar;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import racingcar.utils.InputPreProcessor;

public class InputTest {

    @Test
    void 입력받은_자동차_이름을_파싱한다() {
        String input = "pobi,woni, crong";

        String[] names = InputPreProcessor.processCarNames(input);
        assertThat(names).containsExactly("pobi", "woni", "crong");
    }

    @Test
    void 횟수를_전처리한다() {
        String input = " 5 ";
        int tryCount = InputPreProcessor.processTryCount(input);
        assertThat(tryCount).isEqualTo(5);
    }

    @Test
    void 횟수가_숫자가_아닐_경우_예외처리() {
        String input = "1 2";

        assertThatThrownBy(() -> InputPreProcessor.processTryCount(input)).isInstanceOf(IllegalArgumentException.class)
          .hasMessageContaining("시도 횟수가 적절하지 않습니다.");
    }

    @Test
    void 횟수가_양수가_아닐_경우_예외처리() {
        String input = "-3";

        assertThatThrownBy(() -> InputPreProcessor.processTryCount(input)).isInstanceOf(IllegalArgumentException.class)
          .hasMessageContaining("시도 횟수는 양수여야 합니다.");
    }

    @Test
    void 횟수가_int_최대값을_초과할_경우_예외처리() {
        String input = "2147483648";

        assertThatThrownBy(() -> InputPreProcessor.processTryCount(input)).isInstanceOf(IllegalArgumentException.class)
          .hasMessageContaining("시도 횟수가 적절하지 않습니다.");
    }

}
