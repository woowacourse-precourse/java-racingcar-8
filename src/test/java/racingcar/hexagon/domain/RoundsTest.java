package racingcar.hexagon.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.hexagon.domain.Round.of;

import org.junit.jupiter.api.Test;

public class RoundsTest {

    @Test
    void 초기화검증() {
        final Rounds rounds = Rounds.of(of(3));

        assertThat(rounds.isStarted()).isFalse();
        assertThat(rounds.isFinished()).isFalse();
        assertThat(rounds.getTotalRound()).isEqualTo(of(3));
        assertThat(rounds.getRoundCount()).isEqualTo(of(0));
    }

    @Test
    void 불변식_검증() {
        assertThatThrownBy(() -> Rounds.of(of(0)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 차수_초과해서_오류난다() {
        final Rounds rounds = Rounds.of(of(3));

        rounds.next();
        rounds.next();
        rounds.next();

        assertThat(rounds.isFinished()).isTrue();

        assertThatThrownBy(rounds::next)
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void 동등성_검증() {
        Rounds rounds = Rounds.of(of(3));
        Rounds otherRounds = Rounds.of(of(3));

        assertThat(rounds).isEqualTo(otherRounds);
        assertThat(rounds.hashCode()).isEqualTo(otherRounds.hashCode());
    }
}
