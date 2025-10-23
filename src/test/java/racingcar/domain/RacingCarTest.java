package racingcar.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.Test;
import racingcar.domain.strategy.FixedMoveStrategy;
import racingcar.domain.strategy.MoveStrategy;

public class RacingCarTest {
    @Test
    public void 움직이면_위치가_변해야_한다() {
        // give
        MoveStrategy strategy = new FixedMoveStrategy(true);
        RacingCar rc = RacingCar.from("car1", strategy);

        // when
        rc.move();

        // then
        assertThat(rc.showMoveDistance()).isEqualTo(1);
    }
}
