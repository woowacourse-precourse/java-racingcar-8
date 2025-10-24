package racingcar.racinggame;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

public class RacingRoundTest {

    @Test
    void 음수검증(){
        assertThatIllegalArgumentException().isThrownBy(()-> new RacingRound(-1));
    }

    @Test
    void 마지막라운드라면_false반환(){
        RacingRound racingRound = new RacingRound(0);

        assertThat(racingRound.tryNextRound()).isFalse();
    }

    @Test
    void 라운드가_남아있다면_true를_반환하고_라운드수를_감소시킨다(){
        RacingRound racingRound = new RacingRound(1);

        assertThat(racingRound.tryNextRound()).isTrue();
        assertThat(racingRound.tryNextRound()).isFalse();
    }
}
