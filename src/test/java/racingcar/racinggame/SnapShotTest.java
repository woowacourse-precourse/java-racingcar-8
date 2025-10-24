package racingcar.racinggame;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.racinggame.helper.TestRacingCarsFactory;

class SnapShotTest {

    @Test
    void 가장빠른자동차_추출(){
        List<RacingCar> cars = TestRacingCarsFactory.createRacingCars(3, 7, 8, 8);
        SnapShot snapShot = new SnapShot(cars);

        List<RacingCar> result = snapShot.getMaxPositionCars();

        List<RacingCar> expected = cars.stream().filter(c -> c.getPosition() == 8).toList();
        assertThat(result).containsAll(expected);
    }
}