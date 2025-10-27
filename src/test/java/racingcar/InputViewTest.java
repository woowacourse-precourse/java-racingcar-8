package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("InputView 입력 검증 테스트")
class InputViewTest {

    private InputView createInputViewWith(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        return new InputView();
    }

    @Test
    @DisplayName("정상 입력: pobi,woni,jun → List 생성")
    void validCarNamesInput() {
        InputView inputView = createInputViewWith("pobi,woni,jun\n");
        List<String> names = inputView.readCarNames();
        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("빈 문자열 입력 시 예외 발생")
    void emptyCarNamesThrows() {
        InputView inputView = createInputViewWith("\n");
        assertThatThrownBy(inputView::readCarNames)
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("시도 횟수가 숫자가 아닐 경우 예외 발생")
    void invalidAttemptCountThrows() {
        InputView inputView = createInputViewWith("five\n");
        assertThatThrownBy(inputView::readAttemptCount)
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("시도 횟수가 음수 또는 0일 경우 예외 발생")
    void negativeOrZeroAttemptThrows() {
        InputView inputView = createInputViewWith("0\n");
        assertThatThrownBy(inputView::readAttemptCount)
                .isInstanceOf(IllegalArgumentException.class);
    }
}
