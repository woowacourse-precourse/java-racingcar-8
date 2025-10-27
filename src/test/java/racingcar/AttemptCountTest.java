package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.AttemptCount;

import static org.assertj.core.api.Assertions.*;

public class AttemptCountTest {

    @Test
    @DisplayName("정상 입력은 정수 값으로 변환된다")
    void valid() {
        assertThat(AttemptCount.from("3").value()).isEqualTo(3);
    }

    @Test
    @DisplayName("숫자가 아니면 예외가 발생한다")
    void nonNumericThrows() {
        assertThatThrownBy(() -> AttemptCount.from("a12"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("1 미만이면 예외가 발생한다")
    void lessThanOneThrows() {
        assertThatThrownBy(() -> AttemptCount.from("0"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}