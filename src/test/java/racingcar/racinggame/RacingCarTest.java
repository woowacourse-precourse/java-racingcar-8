package racingcar.racinggame;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import racingcar.racinggame.predicate.BooleanPredicate;

public class RacingCarTest {

    @Test
    void 자동차가_이동한다(){
        RacingCar racingCar = new RacingCar(0);

        racingCar.move(new BooleanPredicate(true));

        assertThat(racingCar.getPosition()).isEqualTo(1);
    }

    @Test
    void 자동차가_이동하지_않는다(){
        RacingCar racingCar = new RacingCar(0);

        racingCar.move(new BooleanPredicate(false));

        assertThat(racingCar.getPosition()).isEqualTo(0);
    }

    @Test
    void 자동차_복제(){
        RacingCar racingCar = new RacingCar(3);

        RacingCar copy = racingCar.copy();
        assertThat(copy.getPosition()).isEqualTo(3);
    }
}
