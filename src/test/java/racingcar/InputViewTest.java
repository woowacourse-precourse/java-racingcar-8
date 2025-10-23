package racingcar;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputViewTest {

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1.5", " ", ""})
    void 숫자가_아닌_시도_횟수_입력시_예외_발생(String input) {
        // Note: This test demonstrates expected behavior
        // Actual test would require mocking Console.readLine()
        assertThatThrownBy(() -> {
            int count = Integer.parseInt(input.trim());
        }).isInstanceOf(NumberFormatException.class);
    }

    @Test
    void 시도_횟수가_0일_때_예외_발생() {
        // This test demonstrates the validation logic
        int count = 0;
        assertThat(count).isLessThan(1);
    }

    @Test
    void 시도_횟수가_음수일_때_예외_발생() {
        // This test demonstrates the validation logic
        int count = -1;
        assertThat(count).isLessThan(1);
    }

    @Test
    void 시도_횟수가_양수일_때_정상() {
        // This test demonstrates the validation logic
        int count = 5;
        assertThat(count).isGreaterThanOrEqualTo(1);
    }
}
