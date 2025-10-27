package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class InputValidatorTest {

    @Test
    void 자동차_이름_파싱_성공() {
        List<String> names = InputValidator.parseCarNames("pobi,woni,jun");

        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 공백_포함_자동차_이름_파싱() {
        List<String> names = InputValidator.parseCarNames("pobi, woni, jun");

        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   ", "     "})
    void 빈_입력값_예외_발생(String input) {
        assertThatThrownBy(() -> InputValidator.parseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있습니다");
    }

    @Test
    void 중복된_이름_예외_발생() {
        assertThatThrownBy(() -> InputValidator.parseCarNames("pobi,woni,pobi"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    @Test
    void 빈_이름_포함_예외_발생() {
        assertThatThrownBy(() -> InputValidator.parseCarNames("pobi,,jun"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("빈 자동차 이름");
    }

    @Test
    void 시도_횟수_파싱_성공() {
        int count = InputValidator.parseAttemptCount("5");

        assertThat(count).isEqualTo(5);
    }

    @Test
    void 공백_포함_시도_횟수_파싱() {
        int count = InputValidator.parseAttemptCount("  5  ");

        assertThat(count).isEqualTo(5);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1.5", "-", ""})
    void 숫자가_아닌_시도_횟수_예외_발생(String input) {
        assertThatThrownBy(() -> InputValidator.parseAttemptCount(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-10"})
    void 음수_또는_0인_시도_횟수_예외_발생(String input) {
        assertThatThrownBy(() -> InputValidator.parseAttemptCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상");
    }
}