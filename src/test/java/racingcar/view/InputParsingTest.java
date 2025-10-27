package racingcar.view;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;

class InputParsingTest {

    @Test
    void 이름_콤마_분리와_trim() {
        assertThat(InputView.parseNames(" pobi , woni, jun "))
                .containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 이름_빈입력_예외() {
        assertThatThrownBy(() -> InputView.parseNames(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도횟수_정수만_허용() {
        assertThat(InputView.parseAttempts(" 5 ")).isEqualTo(5);
        assertThatThrownBy(() -> InputView.parseAttempts("0")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> InputView.parseAttempts("abc")).isInstanceOf(IllegalArgumentException.class);
    }
}
