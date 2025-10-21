package racingcar.domain.racing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class RacingRoundTest {

    @Test
    void 레이싱_라운드_객체_생성() {
        // given
        final int value = 1;

        // when
        final RacingRound round = new RacingRound(value);

        // then
        assertThat(round.getValue()).isEqualTo(1);
    }

    @Test
    void 예외_레이싱_라운드가_1보다_작을_경우() {
        // given
        final int value = 0;

        // when & then
        assertThatThrownBy(() -> new RacingRound(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("레이싱 라운드가 1보다 작을 수 없습니다.");
    }
}