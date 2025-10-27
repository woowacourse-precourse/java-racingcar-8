package racingcar.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PlayCountTest {

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 5, 10})
    void 정상적으로_플레이_횟수를_생성한다(int count) {
        PlayCount playCount = new PlayCount(count);

        assertThat(playCount.count()).isEqualTo(count);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -10})
    void 플레이_횟수가_1_미만이면_예외가_발생한다(int count) {
        assertThatThrownBy(() -> new PlayCount(count))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("플레이 횟수는 1 이상이어야 합니다.");
    }
}
