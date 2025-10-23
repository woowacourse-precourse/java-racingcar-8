package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class RoundTest {
    @Test
    void 시도_횟수_생성_확인() {
        Round round = new Round(5);
        assertThat(round.getCount()).isEqualTo(5);
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0})
    void 시도_횟수가_1이상이_아닐경우_예외(int value) {
        assertThatThrownBy(() -> new Round(value))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
