package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class RaceProgressManagerImplTest {
    private static final String CAR_NAME = "car";

    @Test
    void 결정자가_true를_반환하면_차를_전진시킨다() {
        // given
        ForwardDecider alwaysTrueDecider = () -> true;
        RaceProgressManager raceProgressManager = new RaceProgressManagerImpl(alwaysTrueDecider);

        Cars cars = new Cars(List.of(CAR_NAME));
        Car car = getFirstCar(cars);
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

        Cars cars = new Cars(List.of(CAR_NAME));
        Car car = getFirstCar(cars);
        int expectedForwardDistance = car.getForwardDistance();

        // when
        raceProgressManager.progress(cars);

        // then
        int actualForwardDistance = car.getForwardDistance();
        assertThat(actualForwardDistance).isEqualTo(expectedForwardDistance);
    }

    private Car getFirstCar(Cars car) {
        return car.stream()
                .findFirst()
                .orElseThrow();
    }
}
