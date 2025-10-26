package racingcar.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class RoundTest {

    @Test
    void 시도_횟수가_1이상이면_Round가_정상적으로_생성된다() {
        Round round = Round.from(3);
        assertThat(round.getRound()).isEqualTo(3);
    }

    @Test
    void 시도_횟수가_0이면_예외가_발생해야_한다() {
        assertThatThrownBy(() -> Round.from(0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도_횟수가_음수이면_예외가_발생해야_한다() {
        assertThatThrownBy(() -> Round.from(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
