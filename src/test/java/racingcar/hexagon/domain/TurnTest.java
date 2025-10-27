package racingcar.hexagon.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class TurnTest {

    @Test
    void 초기화검증() {
        final Turn turn = new Turn(3);

        assertThat(turn.isLeft()).isTrue();
        assertThat(turn.left()).isEqualTo(3);
    }

    @Test
    void 불변식_검증() {
        assertThatThrownBy(() -> new Turn(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 차수_초과해서_오류난다() {
        Turn turn = new Turn(3);

        turn = turn.deduct();
        turn = turn.deduct();
        turn = turn.deduct();

        assertThat(turn.isLeft()).isFalse();

        assertThatThrownBy(turn::deduct)
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void 동등성_검증() {
        Turn turn = new Turn(3);
        Turn otherTurn = new Turn(3);

        assertThat(turn).isEqualTo(otherTurn);
        assertThat(turn.hashCode()).isEqualTo(otherTurn.hashCode());
    }
}
