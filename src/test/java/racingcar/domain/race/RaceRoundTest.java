package racingcar.domain.race;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.race.FixedGenerator;
import racingcar.domain.car.Car;

class RaceRoundTest {

    @Test
    @DisplayName("랜덤값이 임계치 이상이면 모든 자동차가 전진한다")
    void moveAllCarsWhenThresholdOrAbove() {
        List<Car> cars = List.of(Car.of("a"), Car.of("b"));
        new RaceRound().runOneRound(cars, new FixedGenerator(9));

        assertThat(cars).extracting(Car::getPosition).containsExactly(1, 1);
    }

    @Test
    @DisplayName("랜덤값이 임계치 미만이면 모든 자동차가 정지한다")
    void stopAllCarsWhenBelowThreshold() {
        List<Car> cars = List.of(Car.of("a"), Car.of("b"));
        new RaceRound().runOneRound(cars, new FixedGenerator(3));

        assertThat(cars).extracting(Car::getPosition).containsExactly(0, 0);
    }
}
