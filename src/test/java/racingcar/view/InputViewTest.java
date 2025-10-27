package racingcar.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputViewTest {

    @DisplayName("쉼표로 구분된 자동차 이름 문자열을 trim 후 리스트로 파싱")
    @Test
    void 자동차_이름_리스트로_파싱() {
        List<String> names = InputView.parseCarNames("pobi, woni, jun");

        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @DisplayName("자동차 이름이 비었거나 5자를 초과하면 예외 발생")
    @Test
    void 유효한_자동차_이름이_아니면_예외() {
        // 빈 이름
        assertThatThrownBy(() -> InputView.parseCarNames(",pobi"))
                .isInstanceOf(IllegalArgumentException.class);

        // 공백 이름
        assertThatThrownBy(() -> InputView.parseCarNames(" ,pobi"))
                .isInstanceOf(IllegalArgumentException.class);

        // 5자를 넘는 이름
        assertThatThrownBy(() -> InputView.parseCarNames("pobi, aaaaaa"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("시도 횟수 문자열을 정수로 변환")
    @Test
    void 시도_횟수_정수_확인() {
        int count = InputView.parseAttemptCount("5");
        assertThat(count).isEqualTo(5);
    }

    @DisplayName("시도 횟수가 숫자가 아니거나 1 미만이면 예외 발생")
    @Test
    void 유효한_시도_횟수가_아니면_예외() {
        assertThatThrownBy(() -> InputView.parseAttemptCount("aaa"))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> InputView.parseAttemptCount("0"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}