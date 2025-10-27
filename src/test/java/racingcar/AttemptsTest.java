package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class AttemptsTest {

    @Test
    @DisplayName("시도 횟수가 양수이면 생성할 수 있다")
    void create_positive() {
        Attempts attempts = new Attempts(5);

        Assertions.assertThat(attempts.getValue()).isEqualTo(5);
    }

    @Test
    @DisplayName("시도 횟수가 0이면 예외를 던진다")
    void create_zero() {
        Assertions.assertThatThrownBy(() -> new Attempts(0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("시도 횟수가 음수이면 예외를 던진다")
    void create_negative() {
        Assertions.assertThatThrownBy(() -> new Attempts(-5))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
