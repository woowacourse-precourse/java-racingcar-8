package racingcar;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {

    @Test
    void 쉼표로_구분된_자동차_이름을_파싱한다() {
        // given
        String input = "pobi,woni,jun";

        // when
        List<String> names = InputValidator.parseCarNames(input);

        // then
        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 자동차_이름_앞뒤_공백을_제거한다() {
        // given
        String input = " pobi , woni , jun ";

        // when
        List<String> names = InputValidator.parseCarNames(input);

        // then
        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 자동차_이름이_5자를_초과하면_예외가_발생한다() {
        // given
        String input = "pobi,javaji,jun";

        // when & then
        assertThatThrownBy(() -> InputValidator.parseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "pobi,,jun", "pobi, ,jun"})
    void 자동차_이름이_빈_문자열이면_예외가_발생한다(String input) {
        // when & then
        assertThatThrownBy(() -> InputValidator.parseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도_횟수를_정수로_변환한다() {
        // given
        String input = "5";

        // when
        int count = InputValidator.parseAttemptCount(input);

        // then
        assertThat(count).isEqualTo(5);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-5"})
    void 시도_횟수가_양수가_아니면_예외가_발생한다(String input) {
        // when & then
        assertThatThrownBy(() -> InputValidator.parseAttemptCount(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1.5", "", " "})
    void 시도_횟수가_숫자_형식이_아니면_예외가_발생한다(String input) {
        // when & then
        assertThatThrownBy(() -> InputValidator.parseAttemptCount(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}

