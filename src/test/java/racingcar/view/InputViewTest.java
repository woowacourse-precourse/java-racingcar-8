package racingcar.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.*;

class InputViewTest {

    @Test
    @DisplayName("시도 횟수가 1 이상인 정수일 경우 예외가 발생하지 않는다.")
    void 정상_입력_시도횟수_검증() {
        assertSimpleTest(() -> {
            assertThatCode(() -> InputView.validateTryCount("5"))
                    .doesNotThrowAnyException();
        });
    }

    @Test
    @DisplayName("시도 횟수가 0일 경우 IllegalArgumentException이 발생한다.")
    void 시도횟수_0일때_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> InputView.validateTryCount("0"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("1 이상");
        });
    }

    @Test
    @DisplayName("시도 횟수가 음수일 경우 IllegalArgumentException이 발생한다.")
    void 시도횟수_음수일때_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> InputView.validateTryCount("-3"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("1 이상");
        });
    }

    @Test
    @DisplayName("시도 횟수가 숫자가 아닐 경우 IllegalArgumentException이 발생한다.")
    void 시도횟수_숫자아님_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> InputView.validateTryCount("abc"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("숫자");
        });
    }

    @Test
    @DisplayName("시도 횟수가 비어 있으면 IllegalArgumentException이 발생한다.")
    void 시도횟수_비어있음_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> InputView.validateTryCount(""))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("숫자");
        });
    }
}
