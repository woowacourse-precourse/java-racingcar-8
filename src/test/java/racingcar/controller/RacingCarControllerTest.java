package racingcar.controller;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RacingCarControllerTest {

    @Test
    @DisplayName("시도 횟수가 0 이하면 예외가 발생한다")
    void validateTryCountWithZero() {
        RacingCarController controller = new RacingCarController();

        assertThatThrownBy(() -> controller.validateAndParseNumber("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 1 이상이어야 합니다.");
    }

    @Test
    @DisplayName("시도 횟수가 숫자가 아니면 예외가 발생한다")
    void validateTryCountWithNonNumber() {
        RacingCarController controller = new RacingCarController();

        assertThatThrownBy(() -> controller.validateAndParseNumber("."))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("숫자를 입력해주세요.");
    }
}
