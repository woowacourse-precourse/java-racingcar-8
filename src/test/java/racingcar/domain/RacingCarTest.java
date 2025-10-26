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
        RacingCar rc = RacingCar.from("car1");

        // when
        rc.move(strategy);

        // then
        assertThat(rc.showMoveDistance()).isEqualTo(1);
    }

    @Test
    public void 움직이지_않으면_위치가_변하지_않는다() {
        // give
        MoveStrategy strategy = new FixedMoveStrategy(false);
        RacingCar rc = RacingCar.from("car1");

        // when
        rc.move(strategy);

        // then
        assertThat(rc.showMoveDistance()).isEqualTo(0);
    }
}
