package racingcar.valid.input;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleInputMoveCountValidatorTest {

    private final ConsoleInputMoveCountValidator consoleInputMoveCountValidator = new ConsoleInputMoveCountValidator();

    @DisplayName("움직일 횟수를 지정하는 숫자 최대 범위 초과")
    @Test
    void move_count_max_range_over_ThrownException() {
        // given
        String moveCount = "1001";

        // when - then
        Assertions.assertThatThrownBy(() -> consoleInputMoveCountValidator.valid(moveCount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("움직일 횟수를 지정하는 숫자 미만 범위 초과")
    @Test
    void move_count_min_range_over_ThrownException() {
        // given
        String moveCount = "0";

        // when - then
        Assertions.assertThatThrownBy(() -> consoleInputMoveCountValidator.valid(moveCount))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @DisplayName("움직일 횟수를 지정하는 숫자 범위 안")
    @Test
    void move_count_max_range_inner_success() {
        // given
        String moveCount = "500";

        // when - then
        consoleInputMoveCountValidator.valid(moveCount);
    }
}