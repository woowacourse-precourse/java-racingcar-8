package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RoundTest {
    @Test
    void 정수로_라운드_생성() {
        // given
        int input = 1;

        // when
        Round round = new Round(input);

        // then
        assertThat(round.value()).isEqualTo(input);
    }
}
