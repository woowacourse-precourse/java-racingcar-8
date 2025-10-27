package racingcar.model.race;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.model.car.Car;
import racingcar.model.car.Cars;

class RaceProgressManagerImplTest {
    private static final String CAR_NAME = "car";

    @Test
    void 결정자가_true를_반환하면_차를_전진시킨다() {
        // given
        ForwardDecider alwaysTrueDecider = () -> true;
        RaceProgressManager raceProgressManager = new RaceProgressManagerImpl(alwaysTrueDecider);

        Car car = Car.from(CAR_NAME);
        Cars cars = new Cars(List.of(car));
        int expectedForwardDistance = car.getForwardDistance() + 1;

        // when
        raceProgressManager.progress(cars);

        // then
        int actualForwardDistance = car.getForwardDistance();
        assertThat(actualForwardDistance).isEqualTo(expectedForwardDistance);
    }

    @Test
    void 결정자가_false를_반환하면_차를_전진시키지_않는다() {
        // given
        ForwardDecider alwaysFalseDecider = () -> false;
        RaceProgressManager raceProgressManager = new RaceProgressManagerImpl(alwaysFalseDecider);

        Car car = Car.from(CAR_NAME);
        Cars cars = new Cars(List.of(car));
        int expectedForwardDistance = car.getForwardDistance();

        // when
        raceProgressManager.progress(cars);

        // then
        int actualForwardDistance = car.getForwardDistance();
        assertThat(actualForwardDistance).isEqualTo(expectedForwardDistance);
    }
}
