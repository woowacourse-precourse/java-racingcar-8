package racingcar.model.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class AttemptTest {
    @Test
    void 숫자_저장_성공_테스트() {
        int attemptNumber = 15;
        Attempt attempt = new Attempt(attemptNumber);

        assertThat(attempt.attemptNumber()).isEqualTo(attemptNumber);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -100})
    void 양수가_아닌_수_저장_실패_테스트(int nonPositiveNumber) {
        assertThatThrownBy(()->new Attempt(nonPositiveNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("실행 횟수는 1이상의 양수를 입력해야 합니다");
    }
}
