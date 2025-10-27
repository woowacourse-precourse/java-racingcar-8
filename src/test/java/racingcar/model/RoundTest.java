package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.model.vo.Round;

class RoundTest {
    @Test
    void 정수로_라운드_생성() {
        // given
        int input = 1;

        // when
        Round round = Round.of(input);

        // then
        assertThat(round.getValue()).isEqualTo(input);
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0})
    void 라운드_생성_시_양수가_아니면_예외처리(int input) {
        // expected
        assertThatThrownBy(() -> Round.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("시도할 횟수는 최소 1번 이상이어야 해요.");
    }

    @Test
    void 라운드_생성_시_최대_횟수를_초과하면_예외처리() {
        // given
        int input = 101;

        // expected
        assertThatThrownBy(() -> Round.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("시도할 횟수는 최대 100번까지 가능해요.");
    }

    @Test
    void 라운드_1씩_감소() {
        // given
        Round round = Round.of(3);

        // when
        Round actual = round.decrease();

        // then
        assertThat(actual.getValue()).isEqualTo(2);
    }

    @Test
    void 라운드가_남아있는지_확인() {
        // given
        Round round = Round.of(3);

        // when
        boolean actual = round.hasNextRound();

        // then
        assertThat(actual).isTrue();
    }

    @Test
    void 라운드_감소_후_0이_되면_다음_라운드_없음() {
        // given
        Round round = Round.of(1);

        // when
        Round actual = round.decrease();

        // then
        assertThat(actual.hasNextRound()).isFalse();
    }
}
