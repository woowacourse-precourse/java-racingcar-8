package racingcar.racinggame;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.racinggame.helper.TestRacingCarsFactory;
import racingcar.racinggame.predicate.BooleanPredicate;

public class RacingGameTest {

    @Test
    void 자동차_전체이동() {
        List<RacingCar> values = TestRacingCarsFactory.createRacingCars(4L, 2L);
        RacingCars racingCars = new RacingCars(values);

        RacingGame racingGame = new RacingGame(new RacingRound(3), racingCars,()->new BooleanPredicate(true));

        racingGame.play();

        assertThat(values.stream().map(RacingCar::getPosition).toList()).containsAll(List.of(7L, 5L));
    }
}
