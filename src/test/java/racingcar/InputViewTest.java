package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.view.InputView;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class InputViewTest {

    private final InputView inputView = new InputView();

    @Test
    @DisplayName("쉼표로 구분된 자동차 이름을 분리한다")
    void splitCarNames() {
        // given
        String input = "pobi,woni,jun";

        // when
        String[] result = inputView.splitCarNames(input);

        // then
        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("자동차 이름의 앞뒤 공백을 제거한다")
    void splitCarNamesWithSpaces() {
        // given
        String input = " pobi , woni , jun ";

        // when
        String[] result = inputView.splitCarNames(input);

        // then
        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("자동차 이름이 하나만 입력된 경우")
    void splitSingleCarName() {
        // given
        String input = "pobi";

        // when
        String[] result = inputView.splitCarNames(input);

        // then
        assertThat(result).containsExactly("pobi");
    }
}
