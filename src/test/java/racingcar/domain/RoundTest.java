package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class RoundTest {
    private static final String VALID_ROUND = "3";
    private static final String INVALID_ROUND = "a";
    private static final String BLANK_ROUND = "";
    private static final String NEGATIVE_ROUND = "-3";

    @Test
    void 차수가_진행될_수_있으면_true_를_반환한다() {
        Round round = Round.from(VALID_ROUND);
        round.next();
        round.next();
        assertThat(round.next()).isEqualTo(true);
    }

    @Test
    void 차수가_더이상_진행될_수_없으면_false_를_반환한다() {
        Round round = Round.from(VALID_ROUND);
        round.next();
        round.next();
        round.next();
        assertThat(round.next()).isEqualTo(false);
    }

    @Test
    void 차수가_같으면_같은_객체로_처리한다() {
        Round round = Round.from(VALID_ROUND);

        assertThat(round).isEqualTo(Round.from(VALID_ROUND));
    }
    @Test

    void 차수가_숫자가_아닐_경우_예외를_던진다() {
        assertThatThrownBy(() -> Round.from(BLANK_ROUND))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("차수는 공백일 수 없습니다");
    }

    @Test
    void 차수가_공백일_경우_예외를_던진다() {
        assertThatThrownBy(() -> Round.from(INVALID_ROUND))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("차수는 숫자여야 합니다");
    }

    @Test
    void 차수가_음수일_경우_예외를_던진다() {
        assertThatThrownBy(() -> Round.from(NEGATIVE_ROUND))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("차수는 양수여야 합니다");
    }
}
