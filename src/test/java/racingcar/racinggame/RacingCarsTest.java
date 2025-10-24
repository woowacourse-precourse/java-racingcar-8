package racingcar.racinggame;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.racinggame.helper.TestRacingCarsFactory;
import racingcar.racinggame.predicate.BooleanPredicate;

class RacingCarsTest {

    @Test
    void 자동차들이동() {
        RacingCars racingCars = new RacingCars(TestRacingCarsFactory.createRacingCars(5L,2L));

        racingCars.moveAll(()->new BooleanPredicate(true));

        List<Long> positions = racingCars.getRacingCars().stream().map(RacingCar::getPosition).toList();
        assertThat(positions).containsAll(List.of(6L, 3L));
    }

    @Test
    void 자동차들이동_실패() {
        RacingCars racingCars = new RacingCars(TestRacingCarsFactory.createRacingCars(5L,2L));

        racingCars.moveAll(()->new BooleanPredicate(false));

        List<Long> positions = racingCars.getRacingCars().stream().map(RacingCar::getPosition).toList();
        assertThat(positions).containsAll(List.of(5L, 2L));
    }

}